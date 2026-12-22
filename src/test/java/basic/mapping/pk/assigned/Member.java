package basic.mapping.pk.assigned;

import jakarta.persistence.*;

@Entity
public class Member {

    @Id
    private String memberId;

    @Column(name = "name", nullable = false)
    private String username;

    public Member() {
    }

    // Getter, Setter ...

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}