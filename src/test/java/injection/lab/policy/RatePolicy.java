package injection.lab.policy;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import study.core.discount.DiscountPolicy;
import study.core.member.Grade;
import study.core.member.Member;

@Component
@Primary
public class RatePolicy implements DiscountPolicy {
    private final int discountPercent = 10;
    @Override
    public int discount(Member member, int price) {
        if (member.getGrade() == Grade.VIP) {
            return price / discountPercent;
        }
        return 0;
    }
}
