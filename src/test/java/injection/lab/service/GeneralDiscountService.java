package injection.lab.service;

import org.springframework.stereotype.Component;
import study.core.discount.DiscountPolicy;
import study.core.member.Member;

@Component
public class GeneralDiscountService {
    private final DiscountPolicy discountPolicy;

    public GeneralDiscountService(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public int calculateDiscount(Member member, int price) {
        return discountPolicy.discount(member, price);
    }

}
