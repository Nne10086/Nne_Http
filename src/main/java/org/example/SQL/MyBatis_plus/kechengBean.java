package org.example.SQL.MyBatis_plus;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@TableName("class")
@ToString
public class kechengBean {

    @TableId
    private int id;

    @TableField("class_name")
    private String class_name;
    private String type;

    public kechengBean(String class_name, String type) {
        this.class_name = class_name;
        this.type = type;
    }
}
