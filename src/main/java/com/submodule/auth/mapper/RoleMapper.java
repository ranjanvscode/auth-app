package com.submodule.auth.mapper;

import com.submodule.auth.dto.RoleDto;
import com.submodule.auth.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    RoleDto toResponse(Role role);

}
