package dasturlash.uz.appnewssite.dto;

import dasturlash.uz.appnewssite.enumtype.Permission;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record RoleDTO(

        @NotBlank
        String name,

        @NotBlank
        String description,

        @NotEmpty
        List<Permission> permissionList

        ) {
}
