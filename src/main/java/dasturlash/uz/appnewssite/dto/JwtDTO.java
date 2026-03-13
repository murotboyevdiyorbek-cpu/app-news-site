package dasturlash.uz.appnewssite.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class JwtDTO {

    private String username;
    private String role;


    public JwtDTO(String username) {
        this.username = username;
    }
}
