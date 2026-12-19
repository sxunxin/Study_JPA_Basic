package basic.mapping.constraint.v2;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Member {

    @Id
    private Long id;

    @Column(unique = true, length = 10)
    private String name;

    public Member() {  
    }  
  
    public Member(Long id, String name) {  
        this.id = id;  
        this.name = name;  
    }

    // Getter, Setter ...
}