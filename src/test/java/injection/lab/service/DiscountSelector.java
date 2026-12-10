package injection.lab.service;

import org.springframework.stereotype.Component;
import study.core.discount.DiscountPolicy;
import study.core.member.Member;

import java.util.List;
import java.util.Map;

@Component
public class DiscountSelector {
    private final Map<String, DiscountPolicy> policyMap;
    private final List<DiscountPolicy> policies;

    public DiscountSelector(Map<String, DiscountPolicy> policyMap, List<DiscountPolicy> policies) {
        this.policyMap = policyMap;
        this.policies = policies;
    }

    public int calculate(String policyName, Member member, int price) {
        DiscountPolicy policy = policyMap.get(policyName);
        if (policy == null) {
            throw new IllegalArgumentException(policyName);
        }
        return policy.discount(member, price);
    }

    public int getPolicyCount() {
        return policies.size();
    }

    public boolean hasPolicy(String policyName) {
        return policyMap.containsKey(policyName);
    }
}
