package com.lcwc.electronic.store.dtos;

//import com.lcwd.electronic.store.entities.Role;
import com.lcwc.electronic.store.vailidate.ImageNameValid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserDto {

    private String userId;

    @Size(min = 3, max = 16, message = "Invalid Name !!")// vaildasn kiye hai
    private String name;

    //@Email(message = "Invalid User Email !!" )
    //@Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Invalid email")
   @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Size(min = 4, max = 6,message = "Invalid gender!!")
    private String gender;

    @NotBlank(message = "write something about Yourself")
    private String about;

   // private List<RoleDto> roles;

    //@pattern

    //@Costom
@ImageNameValid
    private String imageName;
}
