package org.example.Junit5;


import com.sun.scenario.effect.impl.sw.sse.SSEBlend_SRC_OUTPeer;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.TimeUnit;

@SpringBootTest    //使用springboot功能，加入这个注解
public class test {

    @Test    //测试方法@Test
    public void test1(){
        System.out.println("这是测试方法@Test");
    }

    @Test
    @DisplayName("测试方法名字")    //@DisplayName给测试方法起名
    public void test2(){
        System.out.println("@DisplayName起名");
    }

    @Test
    @BeforeEach    //@BeforeEach每个测试方法前执行
    public void test3(){
        System.out.println("@BeforeEach每个测试方法前执行");
    }

    @Test
    @AfterEach    //@AfterEach每个测试方法前执行
    public void test4(){
        System.out.println("@AfterEach每个测试方法后执行");
    }

    @Test
    @BeforeAll    //@BeforeAll所有测试方法前运行
    public static void test5(){
        System.out.println("@BeforeAll所有测试方法前运行");
    }

    @Test
    @AfterAll    //@AfterAll所有测试方法后运行
    public static void test6(){
        System.out.println("@AfterAll所有测试方法后运行");
    }

    @Test
    @Disabled    //@Disable禁止当前测试方法
    public void test7(){
        System.out.println("@Disable禁止当前测试方法");
    }

    @Test
    @Timeout(value = 500 , unit = TimeUnit.MILLISECONDS)    //@Timeout超时报异常
    public void test8(){
        System.out.println("@Timeout超时报异常");
    }

    @RepeatedTest(3)    //@RepeatedTest重复测试
    public void test9(){
        System.out.println("@RepeatedTest重复测试");
    }

}
