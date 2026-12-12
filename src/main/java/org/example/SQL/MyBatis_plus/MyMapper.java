package org.example.SQL.MyBatis_plus;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;

//mapper层
@Mapper
public interface MyMapper extends BaseMapper<kechengBean> {
}
