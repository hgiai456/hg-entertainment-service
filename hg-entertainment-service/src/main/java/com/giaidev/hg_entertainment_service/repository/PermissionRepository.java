package com.giaidev.hg_entertainment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.giaidev.hg_entertainment_service.entity.Permission;

@Repository
public interface PermissionRepository
        extends JpaRepository<
                Permission, String> { // Class Repository này giúp tương tác với dữ liệu <Table Name, Type Value>
}
