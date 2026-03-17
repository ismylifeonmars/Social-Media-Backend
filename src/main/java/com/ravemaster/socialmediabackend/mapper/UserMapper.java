package com.ravemaster.socialmediabackend.mapper;

import com.ravemaster.socialmediabackend.domain.dto.UserDto;
import com.ravemaster.socialmediabackend.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto userDto);
}
