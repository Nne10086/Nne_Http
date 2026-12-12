package org.example.SQL.MyBatis_plus;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

import java.util.List;

//servivr层,自定义方法，等待实现（继承iservice）
@Service  //放入ioc容器
public interface Service_kecheng extends IService<kechengBean> {
    public String zeng(String class_name , String type);
    public String shan(String id);
    public kechengBean cha(String id);
    public Page<kechengBean> chaAll();

}
