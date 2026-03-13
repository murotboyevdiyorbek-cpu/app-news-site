package dasturlash.uz.appnewssite.repository;


import dasturlash.uz.appnewssite.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository  extends JpaRepository<UserEntity, Long> {

    boolean existsByUsername(String username);
    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByUsernameAndEnabledTrue(String username);
}
