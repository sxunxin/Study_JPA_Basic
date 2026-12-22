package basic.mapping.pk.table;  
  
import org.junit.jupiter.api.Test;  
import support.JpaTest;  
  
class TableTest extends JpaTest {  
  
    @Test  
    void save() {  
        Member member = new Member();  
        member.setUsername("memberA");  
  
        System.out.println("=== persist 호출 전");  
        em.persist(member);  
        System.out.println("=== persist 호출 후");  
        System.out.println("member.memberId = " + member.getMemberId());  
  
        System.out.println("=== commit 호출 전");  
        tx.commit();  
    }  
}