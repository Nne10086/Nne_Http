package org.example.SQL.MyBatis;


import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper  //告诉mybatis这是mapper，mapper自动生成代理实现类
public interface kecheng_Mapper {

    @Select("SELECT * FROM class WHERE class_name = #{class_name}")    //定义查询语句，#{class_name}由方法形参传入
    public List<javaBean> javabean11(String class_name);   //返回javabean包装后的对象

    @Insert("INSERT INTO class VALUES(#{class_name} , #{type})")
    public int insert(javaBean javaBean);

    @Delete("DELETE FROM class WHERE class_name = #{class_name}")
    public int delete(String class_name);
}
