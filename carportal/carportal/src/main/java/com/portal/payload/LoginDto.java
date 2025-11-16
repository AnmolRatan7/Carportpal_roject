package com.portal.payload;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class LoginDto {

    private String username;
    private String password;
    /*private String email;
    private String mobile;*/
}
