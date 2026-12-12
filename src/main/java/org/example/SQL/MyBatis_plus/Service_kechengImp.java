package org.example.SQL.MyBatis_plus;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/SQL")
public class Service_kechengImp extends ServiceImpl<MyMapper , kechengBean> implements Service_kecheng{

    @PostMapping("/insert")
    @ResponseBody
    @Override
    public String zeng(@RequestParam("class_name") String class_name , @RequestParam("type") String type) {
        kechengBean kechengBean = new kechengBean(class_name , type);
        int insert = baseMapper.insert(kechengBean);
        if (insert > 0){
            return "成功";
        }
        return "失败";
    }

    @PostMapping("/delete")
    @ResponseBody
    @Override
    public String shan(@RequestParam("id") String id) {
        int i = baseMapper.deleteById(id);
        if (i > 0){
            return "成功";
        }
        return "失败";


    }


    @GetMapping("/select")
    @ResponseBody
    @Override
    public kechengBean cha(@RequestParam("id") String id) {
        kechengBean kechengBean = baseMapper.selectById(id);
        return kechengBean;

    }
    @GetMapping("/selectAll")
    @ResponseBody
    public Page<kechengBean> chaAll(
    ) {
        QueryWrapper<kechengBean> wrapper = new QueryWrapper<>();
        Page<kechengBean> page = new Page<>(1, 3);
        Page<kechengBean> pageResult = this.page(page, wrapper);
        return pageResult;
    }


}
