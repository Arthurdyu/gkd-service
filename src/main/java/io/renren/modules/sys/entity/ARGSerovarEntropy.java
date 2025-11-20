package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

@TableName(value ="arg_serovar_combination")
@Data
public class ARGSerovarEntropy implements Serializable {
    private String arg;
    private String serovar;

    @TableField("Genome_number_of_serovar_carrying_the_ARG")
    private Integer genomeNumberOfSerovarCarryingTheARG;

    @TableField("Total_genome_number_of_the_serovar")
    private Integer totalGenomeNumberOfTheSerovar;

    private Double percent;

    @TableField("Serovar_Entropy")
    private Double serovarEntropy;

    //定义了序列化版本号
    private static final long serialVersionUID = 1L;
}
