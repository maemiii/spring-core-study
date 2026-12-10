package injection.lab.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.core.discount.DiscountPolicy;
import study.core.member.Member;

@Component
public class EventDiscountService {
    private final DiscountPolicy discountPolicy;

    public EventDiscountService(@Qualifier("eventFix") DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public int calculateDiscount(Member member, int price) {
        return discountPolicy.discount(member, price);
    }


}
