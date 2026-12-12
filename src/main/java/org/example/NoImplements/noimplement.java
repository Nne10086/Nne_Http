package org.example.NoImplements;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/NoImplements")
@ResponseBody
public class noimplement {
    @GetMapping("/test1")
    public String test1(){
        return "懒得做";
    }
    @GetMapping("/test2")
    public String test2(){
        return "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <title>Title</title>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h1>Nne_Http</h1>\n" +
                "<h2>\n" +
                "    <form action = \"/login/test1\" method = \"get\">\n" +
                "        <input name = \"name\" placeholder=\"输入账号\">\n" +
                "        <input name = \"mima\" placeholder=\"输入密码\">\n" +
                "        <button type = \"submit\">登录</button>\n" +
                "    </form>\n" +
                "</h2>\n" +
                "\n" +
                "</body>\n" +
                "</html>";
    }
}
