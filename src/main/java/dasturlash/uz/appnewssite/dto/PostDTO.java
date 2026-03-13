package dasturlash.uz.appnewssite.dto;

import jakarta.validation.constraints.NotBlank;

public record PostDTO (


        @NotBlank
        String title,

        @NotBlank
        String text
) {
}
