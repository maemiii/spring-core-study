package study.core.discount;

import study.core.member.Grade;
import study.core.member.Member;

public class FixDiscountPolicy implements DiscountPolicy {
    private final int discountFixAmount = 1000;

    @Override
    public int discount(Member member, int price) {
        if (member.getGrade() == Grade.VIP) {
            return Math.min(price, discountFixAmount);
        }
        return 0;
    }
}
