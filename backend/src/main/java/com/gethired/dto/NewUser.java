package com.gethired.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class NewUser {
    private String name;
    private String email;
    private String password;
}
