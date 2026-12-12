package org.example.File_Up;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RequestMapping("/file_up")
@Controller
public class file_up {


    @PostMapping("/test1")
    public String test1(@RequestParam("file") MultipartFile[] file) throws IOException {    //MultipartFile用于接受文件（此为多文件，用数组）
        if (file.length != 0){    //数组里面有东西
            for (MultipartFile file1 : file){
                if (!file1.isEmpty()){    //每个元素里面都不为空
                    String s = "D:\\SpringBoot-file\\" + file1.getOriginalFilename();    //编写储存路径
                    file1.transferTo(new File(s));    //将放在内存的路径写在硬盘，路径是刚刚的路径
                }
            }
        }
        return "redirect:/index.html";
    }
}
