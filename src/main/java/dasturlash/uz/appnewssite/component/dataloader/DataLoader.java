package dasturlash.uz.appnewssite.component.dataloader;

import dasturlash.uz.appnewssite.entity.RoleEntity;
import dasturlash.uz.appnewssite.entity.UserEntity;
import dasturlash.uz.appnewssite.enumtype.Permission;
import dasturlash.uz.appnewssite.repository.RoleRepository;
import dasturlash.uz.appnewssite.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${spring.sql.init.mode}")
    private String initialMode;

    @Override
    public void run(String @NonNull ... args) throws Exception {

        if(initialMode.equalsIgnoreCase("always")) {

            // Admin roli – barcha huquqlar
            RoleEntity admin = roleRepository.save(new RoleEntity(
                    "ROLE_ADMIN",
                    Arrays.asList(Permission.values()),
                    "Sistema egasi"
            ));

            // User roli – faqat post bilan bog‘liq huquqlar
            RoleEntity user = roleRepository.save(new RoleEntity(
                    "ROLE_USER",
                    Arrays.asList(
                            Permission.ADD_POST,
                            Permission.EDIT_POST,
                            Permission.DELETE_POST
                    ),
                    "Oddiy foydalanuvchi"
            ));

            // Admin foydalanuvchi
            userRepository.save(new UserEntity(
                    "Admin",
                    "admin",
                    passwordEncoder.encode("1234"),
                    admin,
                    true
            ));

            // Oddiy foydalanuvchi
            userRepository.save(new UserEntity(
                    "User",
                    "user",
                    passwordEncoder.encode("1234"),
                    user,
                    true
            ));
        }
    }
}