package study.core.member;

import org.junit.jupiter.api.Test;
import study.core.discount.DiscountPolicy;
import study.core.discount.FixDiscountPolicy;
import study.core.discount.RateDiscountPolicy;
import study.core.order.Order;
import study.core.order.OrderService;
import study.core.order.OrderServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MemberServiceTest {
    MemberRepository repository = new MemoryMemberRepository();
    MemberService service = new MemberServiceImpl(repository);


    @Test
    void 회원가입() {
        // given: 테스트 준비
        Member member = new Member(1L, "Kim", Grade.VIP);

        // when: 테스트할 기능 실행
        service.join(member);
        Member findMember = service.findMember(1L);


        // then: 결과 검증
        assertEquals(1L, findMember.getId());
        assertEquals("Kim", findMember.getName());
        assertEquals(Grade.VIP, findMember.getGrade());
    }

    @Test
    void 존재하지않는회원조회() {
        // given

        // when
        Member findNullMember = service.findMember(999L);

        // then
        assertNull(findNullMember);
    }

    @Test
    void 동일ID회원재등록() {
        // given
        Member oldMember = new Member(1L, "KIM", Grade.VIP);
        Member newMember = new Member(1L, "Park", Grade.VIP);

        // when
        service.join(oldMember);
        service.join(newMember);

        // then
        assertEquals("Park", service.findMember(1L).getName());
    }

    @Test
    void 여러회원등록및조회() {
        // given
        Member member1 = new Member(1L, "Kim", Grade.VIP);
        Member member2 = new Member(2L, "Lee", Grade.BASIC);
        Member member3 = new Member(3L, "Park", Grade.VIP);

        // when
        service.join(member1);
        service.join(member2);
        service.join(member3);

        Member findMember1 = service.findMember(1L);
        Member findMember2 = service.findMember(2L);
        Member findMember3 = service.findMember(3L);

        // then
        assertEquals(1L, findMember1.getId());
        assertEquals(2L, findMember2.getId());
        assertEquals(3L, findMember3.getId());
        assertEquals("Kim", findMember1.getName());
        assertEquals("Lee", findMember2.getName());
        assertEquals("Park", findMember3.getName());
        assertEquals(Grade.VIP, findMember1.getGrade());
        assertEquals(Grade.BASIC, findMember2.getGrade());
        assertEquals(Grade.VIP, findMember3.getGrade());
    }


}
