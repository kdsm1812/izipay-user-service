package com.izipay.user.application.mapper;

import com.izipay.user.application.dto.UserRequest;
import com.izipay.user.application.dto.UserResponse;
import com.izipay.user.domain.usuario.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "status", constant = "ACTIVE")
    User toEntity(UserRequest request);

    UserResponse toResponse(User entity);

    void updateFromRequest(UserRequest request, @MappingTarget User entity);
}