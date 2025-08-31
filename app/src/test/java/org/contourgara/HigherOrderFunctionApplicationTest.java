package org.contourgara;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
class HigherOrderFunctionApplicationTest {
    @Autowired
    UserRepository userRepository;
    @Autowired
    UserRegisterService userRegisterService;

    @Test
    void contextLoads() {
        // assert
        assertThat(userRepository).isNotNull();

        userRegisterService.execute("test");
    }
}
