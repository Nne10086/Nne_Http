package org.example.login;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/login")
public class denglu {

    @GetMapping("/test1")
    public String test(String name , Integer mima , HttpSession session){
        if (name.equals("Nne") && mima == 163021){
            session.setAttribute("name" , name);    //上传到sisson，方便通过阻拦器
            return "redirect:/static/index.html";
        }
        return "redirect:/static/login.html";
    }
}
