package basic.mapping.pk.auto;

import jakarta.persistence.*;

@Entity
public class Member {

    @Id
    @GeneratedValue
    private Long memberId;

    @Column(name = "name", nullable = false)
    private String username;

    public Member() {
    }

    // Getter, Setter ...


    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}