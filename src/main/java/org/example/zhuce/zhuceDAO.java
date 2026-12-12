package org.example.zhuce;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class zhuceDAO {
    @TableId
    private String name;

    private Integer password;
}
