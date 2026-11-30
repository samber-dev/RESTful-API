package kh.edu.istad.restfulapi.mapper;

import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Write mapping logic
    // Source type = User entity as parameter
    // Target type = UserResponse dto as return type

    UserResponse MapUserToUserResponse(User user);

    User MapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    // User MapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void MapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest, @MappingTarget User user);

}