package study.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanDefinitionTest {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


    @AfterEach
    void close() {
        context.close();
    }

    @Test
    void 할인정책_빈정의조회() {
        BeanDefinition discountPolicyDefinition = context.getBeanDefinition("discountPolicy");

        System.out.println("빈 클래스 정보 : " + discountPolicyDefinition.getBeanClassName());
        System.out.println("팩토리 메소드 : " + discountPolicyDefinition.getFactoryMethodName());
        System.out.println("스코프 : " + discountPolicyDefinition.getScope());
    }

    @Test
    void 멤버서비스_빈정의조회() {
        BeanDefinition memberServiceDefinition = context.getBeanDefinition("memberService");

        System.out.println("팩토리 메소드 : " + memberServiceDefinition.getFactoryMethodName());
    }

    @Test
    void 실제객체타입비교() {
        BeanDefinition discountPolicyDefinition = context.getBeanDefinition("discountPolicy");
        Object bean = context.getBean("discountPolicy");
        System.out.println("bean.getClass().getName() : " + bean.getClass().getName());
        System.out.println("discountPolicyDefinition.getBeanClassName() : " + discountPolicyDefinition.getBeanClassName());
    }
}
