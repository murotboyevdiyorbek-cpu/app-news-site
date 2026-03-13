package dasturlash.uz.appnewssite.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "_comment")
public class CommentEntity extends AbstractAuditingEntity {


    @Column(nullable = false,columnDefinition = "text")
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    private PostEntity postEntity;

}
