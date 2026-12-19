package basic.mapping.constraint.v3;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(name = "UK_MEMBER_NAME", columnNames = "name"))
public class Member {

    @Id
    private Long id;

    @Column(length = 10)
    private String name;

    public Member() {
    }

    public Member(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter, Setter ...
}