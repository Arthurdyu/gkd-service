package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName arg_country_combination
 */
@TableName(value ="arg_country_combination")
@Data
public class ARGCountryEntropy implements Serializable {
    /**
     * ARG名称
     */
    private String arg;
    
    /**
     * 国家名称
     */
    private String country;

    /**
     * 携带该ARG的国家基因组数量
     */
    @TableField("Genome_number_of_country_carrying_the_ARG")
    private Integer genomeNumberOfCountryCarryingTheARG;

    /**
     * 该国家的总基因组数量
     */
    @TableField("Total_genome_number_of_the_country")
    private Integer totalGenomeNumberOfTheCountry;

    /**
     * 百分比 (携带该arg的国家的菌株测序量 / 该国家中菌株测序量 * 100%)
     */
    @TableField("Percent")
    private Double percent;

    /**
     * 国家熵值
     */
    @TableField("Country_Entropy")
    private Double countryEntropy;
    
    private static final long serialVersionUID = 1L;
}