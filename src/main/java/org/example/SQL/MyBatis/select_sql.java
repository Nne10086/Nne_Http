package org.example.SQL.MyBatis;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller  //声明这个是响应类
@RequestMapping("/SQL1")
public class select_sql {

    @Autowired             //自动注入对象(mybatis自动生成代理实现mapper类 )
    kecheng_Mapper kechengMapper;

    @ResponseBody
    @GetMapping("/select1")
    public List<javaBean> test1(@RequestParam("class_name") String class_name){
        List<javaBean> list = kechengMapper.javabean11(class_name);     //执行mapper方法（mybatis生成自动代理实现类）
        return list;
    }


    @ResponseBody
    @PostMapping("/insert1")
    public String insert(@RequestParam("class_name") String class_name , @RequestParam("type") String type) {
        javaBean javaBean = new javaBean(class_name, type);
        int rows = kechengMapper.insert(javaBean);    //执行kecheng_Mapper接口方法（mybatis生成自动代理实现类）
        if (rows > 0) {
            return "成功";
        } else {
            return "失败";

        }
    }


    @ResponseBody
    @PostMapping("/delete1")
    public String delete(@RequestParam("class_name") String class_name) {
        int rows = kechengMapper.delete(class_name);    //执行kecheng_Mapper接口方法（mybatis生成自动代理实现类）
        if (rows > 0) {
            return "成功";
        } else {
            return "失败";

        }
    }





}
