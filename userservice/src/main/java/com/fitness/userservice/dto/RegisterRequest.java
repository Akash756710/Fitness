package com.fitness.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    @NotBlank(message = "Email is requied")
    @Email(message = "invalid email formate")
    private  String email;

    @NotBlank(message = "password is requied")
    @Size(min=6,message = "password should be minimum 6 character")
    private  String password;
    private String firstName;
    private String lastName;



}
