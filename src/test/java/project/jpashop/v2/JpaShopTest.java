package project.jpashop.v2;

import project.jpashop.v2.domain.Item;
import project.jpashop.v2.domain.Member;
import project.jpashop.v2.domain.Order;
import project.jpashop.v2.domain.OrderItem;
import project.jpashop.v2.domain.OrderStatus;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import java.time.LocalDateTime;

class JpaShopTest extends JpaTest {

    @Test
    void order() {
        Member member = new Member();
        member.setName("회원1");
        em.persist(member);

        Item item = new Item();
        item.setName("JPA BOOK");
        item.setPrice(10000);
        item.setStockQuantity(100);
        em.persist(item);

        Order order = new Order();
        order.setMember(member); // 참조로 연관관계 설정
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.ORDER);
        em.persist(order);

        OrderItem orderItem = new OrderItem();
        orderItem.setItem(item);
        orderItem.setOrderPrice(10000);
        orderItem.setCount(2);
        order.addOrderItem(orderItem); // 연관관계 편의 메서드
        em.persist(orderItem);

        em.flush();
        em.clear();

        Order findOrder = em.find(Order.class, order.getOrderId());
        System.out.println("주문 회원 = " + findOrder.getMember().getName());

        for (OrderItem findOrderItem : findOrder.getOrderItems()) {
            System.out.println("주문 상품 = " + findOrderItem.getItem().getName()
                    + ", 수량 = " + findOrderItem.getCount());
        }

        tx.commit();
    }
}