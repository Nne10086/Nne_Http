package org.example.Profile.Profile_zhujie;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component  //交给springboot
@ConfigurationProperties(prefix = "dog")    //读取配置文件
public interface Person {
    String getName();
    String getAge();
}
