package dasturlash.uz.appnewssite.dto;

import jakarta.validation.constraints.NotBlank;

public record UserDTO(

        @NotBlank
         Long id,

        @NotBlank
        String fullName,

        @NotBlank
        String username,

        @NotBlank
        String role




) {
}
