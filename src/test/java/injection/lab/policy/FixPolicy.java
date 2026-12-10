package injection.lab.policy;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import study.core.discount.DiscountPolicy;
import study.core.member.Grade;
import study.core.member.Member;

@Component
@Qualifier("eventFix")
public class FixPolicy implements DiscountPolicy {
    private final int discountAmount = 1000;

    @Override
    public int discount(Member member, int price) {
        if (member.getGrade() == Grade.VIP) {
            return Math.min(price, discountAmount);
        }
        return 0;
    }
}
