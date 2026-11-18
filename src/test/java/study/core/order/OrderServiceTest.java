package study.core.order;

import org.junit.jupiter.api.Test;
import study.core.discount.FixDiscountPolicy;
import study.core.discount.RateDiscountPolicy;
import study.core.member.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderServiceTest {
    MemberRepository repository = new MemoryMemberRepository();
    MemberService service = new MemberServiceImpl(repository);
    OrderService fixOrderService = new OrderServiceImpl(repository, new FixDiscountPolicy());
    OrderService rateOrderService = new OrderServiceImpl(repository, new RateDiscountPolicy());

    @Test
    void VIP고정할인() {
        Member member1 = new Member(1L, "Kim", Grade.VIP);
        Member member5 = new Member(5L, "Lee", Grade.VIP);


        service.join(member1);
        service.join(member5);

        Order order1 = fixOrderService.createOrder(1L, "물건", 20000);
        Order order5 = fixOrderService.createOrder(5L, "물건", 500);


        assertEquals(19000, order1.calculatePrice());
        assertEquals(1000, order1.getDiscountPrice());

        assertEquals(0, order5.calculatePrice());
        assertEquals(500, order5.getDiscountPrice());
    }

    @Test
    void VIP비율할인() {
        Member member3 = new Member(3L, "Park", Grade.VIP);
        Member member6 = new Member(6L, "Park", Grade.VIP);

        service.join(member3);
        service.join(member6);

        Order order3 = rateOrderService.createOrder(3L, "물건", 20000);
        Order order6 = rateOrderService.createOrder(6L, "물건", 15555);

        assertEquals(18000, order3.calculatePrice());
        assertEquals(2000, order3.getDiscountPrice());

        assertEquals(14000, order6.calculatePrice());
        assertEquals(1555, order6.getDiscountPrice());

    }

    @Test
    void BASIC할인() {
        // given
        Member member2 = new Member(2L, "Lee", Grade.BASIC);
        Member member4 = new Member(4L, "Kim", Grade.BASIC);

        // when
        service.join(member2);
        service.join(member4);

        Order order2 = fixOrderService.createOrder(2L, "물건", 20000);
        Order order4 = rateOrderService.createOrder(4L, "물건", 20000);


        // then

        assertEquals(20000, order2.calculatePrice());
        assertEquals(0, order2.getDiscountPrice());


        assertEquals(20000, order4.calculatePrice());
        assertEquals(0, order4.getDiscountPrice());




    }
}
