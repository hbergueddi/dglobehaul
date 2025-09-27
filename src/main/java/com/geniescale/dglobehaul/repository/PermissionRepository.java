package com.geniescale.dglobehaul.repository;

import com.geniescale.dglobehaul.model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Integer> {

  void  deleteAllByRoleId(Integer id);
}
