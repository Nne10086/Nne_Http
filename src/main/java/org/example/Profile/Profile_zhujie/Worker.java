package org.example.Profile.Profile_zhujie;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix="person")
@Profile("test")    //test环境才有用
public class Worker implements Person {

    private String name;
    private String age;

}