package org.example.Profile;

import org.example.Profile.Profile_zhujie.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class test {
    @Autowired
    Person person;

    @GetMapping("/Profile/test")
    public Person test1(){
        return person;
    }
}
