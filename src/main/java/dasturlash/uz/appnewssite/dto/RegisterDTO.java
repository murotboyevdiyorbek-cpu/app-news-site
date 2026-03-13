package dasturlash.uz.appnewssite.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterDTO(

       @NotBlank
       String fullName,

       @NotBlank
       String username,

       @NotBlank
       String password,

       @NotBlank
       String prePassword
){

}
