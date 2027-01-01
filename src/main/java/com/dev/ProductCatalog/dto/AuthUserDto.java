package com.dev.ProductCatalog.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthUserDto {

    private Long id;
    private String email;
    private String role;
}
