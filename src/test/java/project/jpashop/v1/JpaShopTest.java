package project.jpashop.v1;

import org.junit.jupiter.api.Test;
import project.jpashop.v1.domain.Member;
import project.jpashop.v1.domain.Order;
import project.jpashop.v1.domain.OrderStatus;
import support.JpaTest;

import java.time.LocalDateTime;

class JpaShopTest extends JpaTest {

    @Test
    void createTable() {
        // 생성되는 DDL만 확인한다.
        tx.commit();
    }

    @Test
    void findOrderMember() {
        Member member = new Member();
        member.setName("memberA");
        member.setCity("서울");
        member.setStreet("강남대로");
        member.setZipcode("12345");
        em.persist(member);

        Order order = new Order();
        order.setMemberId(member.getMemberId()); // 회원의 식별자를 직접 보관
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.ORDER);
        em.persist(order);

        em.flush();
        em.clear();

        System.out.println("=== 주문 조회");
        Order findOrder = em.find(Order.class, order.getOrderId());

        System.out.println("=== 주문한 회원 조회");
        Long memberId = findOrder.getMemberId();
        Member findMember = em.find(Member.class, memberId);
        System.out.println("findMember.name = " + findMember.getName());

        tx.commit();
    }
}