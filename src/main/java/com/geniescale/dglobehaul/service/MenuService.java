package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.MenuDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.MenuMapper;
import com.geniescale.dglobehaul.model.Menu;
import com.geniescale.dglobehaul.repository.MenuRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MenuService {
    private final MenuRepository menuRepository;
    private final MenuMapper menuMapper;

    public MenuService(MenuRepository menuRepository, MenuMapper menuMapper) {
        this.menuMapper = menuMapper;
        this.menuRepository = menuRepository;
    }

    public MenuDTO save(MenuDTO menuDTO) {
        Menu menu = menuRepository.save(menuMapper.toEntity(menuDTO));
        return menuMapper.toDto(menu);
    }

    public MenuDTO findById(Integer id) {
        Optional<Menu> menu = menuRepository.findById(id);
        if (!menu.isPresent()) {
            throw new EntityNotFoundException("Menu not found");
        }
        return menuMapper.toDto(menu.get());
    }

    public MenuDTO update(MenuDTO menuDTO) {
        Optional<Menu> menu = menuRepository.findById(menuDTO.getId());
        if (!menu.isPresent()) {
            throw new EntityNotFoundException("Menu not found");
        }
        Menu menuToUpdate = menuMapper.toEntity(menuDTO);
        return menuMapper.toDto(menuRepository.save(menuToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Menu> menu = menuRepository.findById(id);
        if (!menu.isPresent()) {
            throw new EntityNotFoundException("Menu not found");
        }
        menuRepository.delete(menu.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<MenuDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Menu> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Menu> page = menuRepository.findAll(spec, pageable);
        return page.map(menuMapper::toDto);
    }

    public List<MenuDTO> findAll() {
        return menuMapper.toDtos(menuRepository.findAll());
    }
}
