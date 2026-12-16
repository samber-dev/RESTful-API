package kh.edu.istad.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank @Size(min = 5,max = 25) String username,
        @NotBlank @Size(min = 15,max = 50) String password,
        @NotBlank @Size(min = 5,max = 50) String fullName){
}