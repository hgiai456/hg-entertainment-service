package com.giaidev.hg_entertainment_service.mapper;

import org.mapstruct.Mapper;

import com.giaidev.hg_entertainment_service.dto.request.PermissionRequest;
import com.giaidev.hg_entertainment_service.dto.response.PermissionResponse;
import com.giaidev.hg_entertainment_service.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
