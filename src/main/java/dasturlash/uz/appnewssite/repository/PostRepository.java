package dasturlash.uz.appnewssite.repository;

import dasturlash.uz.appnewssite.entity.PostEntity;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<PostEntity,Long> {

    boolean existsById(@Valid Long id);

}
