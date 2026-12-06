package az.goalland.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "football_fields")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FootballField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @Setter
    @Column(name = "field_number", nullable = false)
    private Integer fieldNumber;

    @Setter
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public FootballField(Branch branch, Integer fieldNumber, String name) {
        this.branch = branch;
        this.fieldNumber = fieldNumber;
        this.name = name;
    }
}
