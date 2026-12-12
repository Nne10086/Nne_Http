package org.example.Junit5;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Assertion {

    public int jia(int i , int j){
        int a = i + j;
        return a;
    }


    @Test
    @DisplayName("测试简单断言")
    public void test1(){
        Object o = new Object();
        assertEquals(3,jia(1, 2) , "两个值不一样");    //期望值与实际值是否相同，一样断言成功
        assertSame(o , o , "两个对象不一样");    //期望对象与实际对象是否一样，一样断言成功
    }


    @Test
    @DisplayName("测试数组断言")
    public void test2(){
        int a[] = {1 , 2 , 3};
        assertArrayEquals(a , a , "两个数组不一样");    //期望数组和实际数组是不是一样，一样断言成功
    }


    @Test
    @DisplayName("异常断言")
    public void test3(){
        assertThrows(Exception.class , () -> {int a = 10/0;} , "业务逻辑应该是错的，但是没有抛异常");    //业务逻辑抛出指定异常，断言成功，不显示错误
    }


    @Test
    @DisplayName("快速失败")
    public void test4(){
        if (1 == 1){
            fail("快速失败");    //用于快速结束测试
        }
    }


}
