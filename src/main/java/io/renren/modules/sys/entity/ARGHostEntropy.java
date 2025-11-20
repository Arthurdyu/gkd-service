package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@TableName(value ="arg_host_combination")
@Data
public class ARGHostEntropy implements Serializable {
    private String arg;
    private String host;

    @TableField("Genome_number_of_host_carrying_the_ARG")
    private Integer genomeNumberOfHostCarryingTheARG;

    @TableField("Total_genome_number_of_the_host")
    private Integer totalGenomeNumberOfTheHost;

    private Double percent;

    @TableField("Niche_Entropy")
    private Double hostEntropy;

    //定义序列化版本号
    private static final long serialVersionUID = 1L;
}
