package dasturlash.uz.appnewssite.entity;

import dasturlash.uz.appnewssite.enumtype.Permission;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "_user")
public class UserEntity extends AbstractAuditingEntity implements UserDetails {

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    private RoleEntity role;

    private boolean enabled;

    private boolean accountNonExpired = true;

    private boolean accountNonLocked = true;

    private boolean credentialsNonExpired  = true;



    @Override
    @Nonnull
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if(role == null){
            return Collections.emptyList();
        }

        List<Permission> permissionList = role.getPermissionList();
        Set<GrantedAuthority>  grantedAuthorities = new HashSet<>();
        for (Permission permission : permissionList) {
            grantedAuthorities.add(new SimpleGrantedAuthority(permission.name()));
        }
        return grantedAuthorities;
    }

    public UserEntity(String fullName, String username, String password, RoleEntity role, boolean enabled) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.role = role;
        this.enabled = enabled;
    }
}
