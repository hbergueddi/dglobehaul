package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.*;
import com.geniescale.dglobehaul.mapper.RoleMapper;
import com.geniescale.dglobehaul.model.Action;
import com.geniescale.dglobehaul.model.Menu;
import com.geniescale.dglobehaul.model.Permission;
import com.geniescale.dglobehaul.model.Role;
import com.geniescale.dglobehaul.repository.ActionRepository;
import com.geniescale.dglobehaul.repository.MenuRepository;
import com.geniescale.dglobehaul.repository.PermissionRepository;
import com.geniescale.dglobehaul.repository.RoleRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@Service
public class RoleService {
    private final RoleMapper roleMapper;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    private final MenuRepository menuRepository;
    private final ActionRepository actionRepository;
    public RoleService(RoleMapper roleMapper, RoleRepository roleRepository, PermissionRepository permissionRepository, MenuRepository menuRepository, ActionRepository actionRepository) {
        this.roleMapper = roleMapper;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.menuRepository = menuRepository;
        this.actionRepository = actionRepository;
    }

    @Transactional
    public RoleDTO save(CreateRoleRequest request) {
        // création du rôle
        Role role = new Role();
        role.setLabel(request.label());
        Role savedRole = roleRepository.save(role);

        // assigner les permissions
        List<Permission> permissions = request.permissions().stream().map(item -> {
            Menu menu = menuRepository.findById(item.menuId())
                    .orElseThrow(() -> new EntityNotFoundException("Menu not found with id " + item.menuId()));

            Action action = actionRepository.findById(item.actionId())
                    .orElseThrow(() -> new EntityNotFoundException("Action not found with id " + item.actionId()));

            Permission permission = new Permission();
            permission.setRole(savedRole);
            permission.setMenu(menu);
            permission.setAction(action);
            permission.setGranted(item.granted());
            return permission;
        }).toList();

        permissionRepository.saveAll(permissions);

        // rattacher à l’objet role
        savedRole.setPermissions(permissions);

        return roleMapper.toDto(savedRole);
    }
    @Transactional
    public RoleDTO update(UpdateRoleRequest request) {
        // 1) Vérifier que le rôle existe
        Role existingRole = roleRepository.findById(request.id())
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id " + request.id()));

        // 2) Mettre à jour le libellé du rôle
        existingRole.setLabel(request.label());
        roleRepository.save(existingRole);

        // 3) Supprimer les anciennes permissions
       permissionRepository.deleteAllByRoleId(existingRole.getId());

        // 4) Recréer les permissions à partir du request
        List<Permission> newPermissions = request.permissions().stream().map(item -> {
            Menu menu = menuRepository.findById(item.menuId())
                    .orElseThrow(() -> new EntityNotFoundException("Menu not found with id " + item.menuId()));
            Action action = actionRepository.findById(item.actionId())
                    .orElseThrow(() -> new EntityNotFoundException("Action not found with id " + item.actionId()));

            Permission permission = new Permission();
            permission.setRole(existingRole);
            permission.setMenu(menu);
            permission.setAction(action);
            permission.setGranted(item.granted());
            return permission;
        }).toList();

        permissionRepository.saveAll(newPermissions);

        // 5) rattacher la nouvelle liste au rôle en mémoire
        existingRole.setPermissions(newPermissions);

        return roleMapper.toDto(existingRole);
    }

    public ResponseMessage delete(Integer roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + roleId));
        permissionRepository.deleteAll(role.getPermissions());
        roleRepository.delete(role);
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }

    public List<RoleDTO> findAll() {
        return roleMapper.toDtos(roleRepository.findAll());
    }

    public RoleDTO findById(Integer id) {
        Optional<Role> role = roleRepository.findById(id);
        if (!role.isPresent()) {
            throw new EntityNotFoundException("Role not found with id: " + id);
        }
        return roleMapper.toDto(role.get());
    }

    public Page<RoleDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Role> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Role> page = roleRepository.findAll(spec, pageable);
        return page.map(roleMapper::toDto);
    }

}
