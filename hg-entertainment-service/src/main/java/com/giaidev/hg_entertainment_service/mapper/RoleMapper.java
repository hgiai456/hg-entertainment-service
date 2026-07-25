package com.giaidev.hg_entertainment_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.giaidev.hg_entertainment_service.dto.request.RoleRequest;
import com.giaidev.hg_entertainment_service.dto.response.RoleResponse;
import com.giaidev.hg_entertainment_service.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
