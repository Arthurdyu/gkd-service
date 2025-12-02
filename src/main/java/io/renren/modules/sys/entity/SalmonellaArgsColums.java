package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.IdType;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * salmonella_args_colums表实体类
 * @TableName salmonella_args_colums
 */
@TableName(value = "salmonella_args_colums")
@Data
public class SalmonellaArgsColums implements Serializable {
    /**
     * strain
     */
    @TableId(value = "strain", type = IdType.NONE)
    private String strain;

    /**
     * args_numfound
     */
    private Integer argsNumfound;

    /**
     * args_numfound_true
     */
    private Integer argsNumfoundTrue;

    /**
     * args
     */
    private String args;

    //定义了序列化版本号
    private static final long serialVersionUID = 1L;
}
