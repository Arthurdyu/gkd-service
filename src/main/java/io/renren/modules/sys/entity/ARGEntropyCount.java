package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * ARG熵值统计实体类
 * @TableName arg_entropy_count
 */
@TableName(value ="arg_entropy_count")
@Data
public class ARGEntropyCount implements Serializable {
    /**
     * ARG名称
     */
    private String arg;

    /**
     * 国家熵值
     */
    private Double countryEntropy;

    /**
     * 国家数量
     */
    private Integer countryNumber;

    /**
     * 国家流行度
     */
    private Double countryPrevalence;

    /**
     * 生态位熵值
     */
    private Double nicheEntropy;

    /**
     * 生态位数量
     */
    private Integer nicheNumber;

    /**
     * 生态位流行度
     */
    private Double nichePrevalence;

    /**
     * 血清型熵值
     */
    private Double serovarEntropy;

    /**
     * 血清型数量
     */
    private Integer serovarNumber;

    /**
     * 血清型流行度
     */
    private Double serovarPrevalence;

    /**
     * 总国家数
     */
    private Integer totalCountryNumber;

    /**
     * 总生态位数
     */
    private Integer totalNicheNumber;

    /**
     * 总血清型数
     */
    private Integer totalSerovarNumber;

    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        ARGEntropyCount other = (ARGEntropyCount) that;
        return (this.getArg() == null ? other.getArg() == null : this.getArg().equals(other.getArg()))
            && (this.getCountryEntropy() == null ? other.getCountryEntropy() == null : this.getCountryEntropy().equals(other.getCountryEntropy()))
            && (this.getCountryNumber() == null ? other.getCountryNumber() == null : this.getCountryNumber().equals(other.getCountryNumber()))
            && (this.getCountryPrevalence() == null ? other.getCountryPrevalence() == null : this.getCountryPrevalence().equals(other.getCountryPrevalence()))
            && (this.getNicheEntropy() == null ? other.getNicheEntropy() == null : this.getNicheEntropy().equals(other.getNicheEntropy()))
            && (this.getNicheNumber() == null ? other.getNicheNumber() == null : this.getNicheNumber().equals(other.getNicheNumber()))
            && (this.getNichePrevalence() == null ? other.getNichePrevalence() == null : this.getNichePrevalence().equals(other.getNichePrevalence()))
            && (this.getSerovarEntropy() == null ? other.getSerovarEntropy() == null : this.getSerovarEntropy().equals(other.getSerovarEntropy()))
            && (this.getSerovarNumber() == null ? other.getSerovarNumber() == null : this.getSerovarNumber().equals(other.getSerovarNumber()))
            && (this.getSerovarPrevalence() == null ? other.getSerovarPrevalence() == null : this.getSerovarPrevalence().equals(other.getSerovarPrevalence()))
            && (this.getTotalCountryNumber() == null ? other.getTotalCountryNumber() == null : this.getTotalCountryNumber().equals(other.getTotalCountryNumber()))
            && (this.getTotalNicheNumber() == null ? other.getTotalNicheNumber() == null : this.getTotalNicheNumber().equals(other.getTotalNicheNumber()))
            && (this.getTotalSerovarNumber() == null ? other.getTotalSerovarNumber() == null : this.getTotalSerovarNumber().equals(other.getTotalSerovarNumber()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getArg() == null) ? 0 : getArg().hashCode());
        result = prime * result + ((getCountryEntropy() == null) ? 0 : getCountryEntropy().hashCode());
        result = prime * result + ((getCountryNumber() == null) ? 0 : getCountryNumber().hashCode());
        result = prime * result + ((getCountryPrevalence() == null) ? 0 : getCountryPrevalence().hashCode());
        result = prime * result + ((getNicheEntropy() == null) ? 0 : getNicheEntropy().hashCode());
        result = prime * result + ((getNicheNumber() == null) ? 0 : getNicheNumber().hashCode());
        result = prime * result + ((getNichePrevalence() == null) ? 0 : getNichePrevalence().hashCode());
        result = prime * result + ((getSerovarEntropy() == null) ? 0 : getSerovarEntropy().hashCode());
        result = prime * result + ((getSerovarNumber() == null) ? 0 : getSerovarNumber().hashCode());
        result = prime * result + ((getSerovarPrevalence() == null) ? 0 : getSerovarPrevalence().hashCode());
        result = prime * result + ((getTotalCountryNumber() == null) ? 0 : getTotalCountryNumber().hashCode());
        result = prime * result + ((getTotalNicheNumber() == null) ? 0 : getTotalNicheNumber().hashCode());
        result = prime * result + ((getTotalSerovarNumber() == null) ? 0 : getTotalSerovarNumber().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", arg=").append(arg);
        sb.append(", countryEntropy=").append(countryEntropy);
        sb.append(", countryNumber=").append(countryNumber);
        sb.append(", countryPrevalence=").append(countryPrevalence);
        sb.append(", nicheEntropy=").append(nicheEntropy);
        sb.append(", nicheNumber=").append(nicheNumber);
        sb.append(", nichePrevalence=").append(nichePrevalence);
        sb.append(", serovarEntropy=").append(serovarEntropy);
        sb.append(", serovarNumber=").append(serovarNumber);
        sb.append(", serovarPrevalence=").append(serovarPrevalence);
        sb.append(", totalCountryNumber=").append(totalCountryNumber);
        sb.append(", totalNicheNumber=").append(totalNicheNumber);
        sb.append(", totalSerovarNumber=").append(totalSerovarNumber);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}