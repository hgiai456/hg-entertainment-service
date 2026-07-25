package com.giaidev.hg_entertainment_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.giaidev.hg_entertainment_service.dto.request.PermissionRequest;
import com.giaidev.hg_entertainment_service.dto.response.PermissionResponse;
import com.giaidev.hg_entertainment_service.entity.Permission;
import com.giaidev.hg_entertainment_service.mapper.PermissionMapper;
import com.giaidev.hg_entertainment_service.repository.PermissionRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionService {
    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    public PermissionResponse create(PermissionRequest request) {
        Permission permission = permissionMapper.toPermission(request);
        permission = permissionRepository.save(permission);
        return permissionMapper.toPermissionResponse(permission);
    }

    public List<PermissionResponse> getAll() {
        var permissios = permissionRepository.findAll();
        return permissios.stream().map(permissionMapper::toPermissionResponse).toList();
    }

    public void delete(String permission) {
        permissionRepository.deleteById(permission);
    }
}
