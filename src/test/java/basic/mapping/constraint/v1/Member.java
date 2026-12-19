package basic.mapping.constraint.v1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Member {

    @Id
    private Long id;

    @Column(nullable = false, length = 10)
    private String name;

    public Member() {  
    }  
  
    public Member(Long id, String name) {  
        this.id = id;  
        this.name = name;  
    }

    // Getter, Setter ...
}