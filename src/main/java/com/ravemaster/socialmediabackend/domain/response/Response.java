package com.ravemaster.socialmediabackend.domain.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.ravemaster.socialmediabackend.domain.dto.*;
import lombok.Builder;
import lombok.Data;

import java.util.List;
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {

    //Generic
    private int status;
    private String message;

    //for login and register
    private AuthResponse authResponse;

    //for pagination
    private PaginationResponse paginationResponse;

    //data output optionals
    private UserDto user;
    private List<UserDto> users;

    //for errors
    private ApiErrorResponse apiErrorResponse;
}
