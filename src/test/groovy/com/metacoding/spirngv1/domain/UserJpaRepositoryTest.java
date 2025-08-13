package com.metacoding.spirngv1.domain;

import com.metacoding.spirngv1.domain.user.User;
import com.metacoding.spirngv1.domain.user.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

@Import({UserJpaRepository.class}) //CONTONET가 아니라서 주입하는거임 IOC에 뜨라고
@DataJpaTest //EntityManager //db도 뜸
public class UserJpaRepositoryTest {

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Test
    public void cache_test() {
        User u1 = userJpaRepository.findById(1);
        User u2 = userJpaRepository.findById(2);
    }





}
