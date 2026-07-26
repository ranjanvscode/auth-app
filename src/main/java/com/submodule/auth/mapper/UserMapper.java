package com.submodule.auth.mapper;

import com.submodule.auth.dto.request.RegisterRequest;
import com.submodule.auth.dto.response.UserResponse;
import com.submodule.auth.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring",  uses = RoleMapper.class)
public interface UserMapper {

    User toEntity(RegisterRequest registerRequest);


    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);
}
