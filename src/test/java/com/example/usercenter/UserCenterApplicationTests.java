package com.example.usercenter;

import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@MapperScan("com.example.usercenter.mapper")
class UserCenterApplicationTests {

    @Test
    void contextLoads() {
    }

}
