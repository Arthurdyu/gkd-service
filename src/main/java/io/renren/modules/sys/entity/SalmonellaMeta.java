package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName salmonella_meta
 */
@TableName(value ="salmonella_meta")
@Data
public class SalmonellaMeta implements Serializable {
    /**
     * 
     */
    @TableId(value = "strain", type = IdType.NONE)
    private String strain;

    /**
     * 
     */
    private Integer collectionYear;

    /**
     * 
     */
    private String country;

    /**
     * 
     */
    private String isolationSource;

    /**
     * 
     */
    private String host;

    /**
     * 
     */
    private String oneHealth;

    /**
     * 
     */
    private String oneHealthSecondary;

    /**
     * 
     */
    private String oneHealthTertiary;

    /**
     * 
     */
    private String sourceOfAnimalHuman;

    /**
     * 
     */
    private String originalCopy;

    /**
     * 
     */
    private String diseaseDetail;

    /**
     * 
     */
    private String hostSpeciesClassfication;

    /**
     * 
     */
    private String serovar;

    /**
     * 
     */
    @TableField("subspecies_1")
    private String subspecies1;

    /**
     * 
     */
    @TableField("subspecies_2")
    private String subspecies2;

    /**
     * 
     */
    private String st;

    /**
     * 
     */
    private Integer argNumber;

    /**
     * 
     */
    private String argList;

    /**
     * 
     */
    private Integer tetracycline;

    /**
     * 
     */
    private Integer aminoglycoside;

    /**
     * 
     */
    private Integer betalactam;

    /**
     * 
     */
    private Integer amphenicol;

    /**
     * 
     */
    private Integer quinolone;

    /**
     * 
     */
    private Integer sulphonamide;

    /**
     * 
     */
    private Integer trimethoprim;

    /**
     * 
     */
    private Integer macrolide;

    /**
     * 
     */
    private Integer fosfomycin;

    /**
     * 
     */
    private Integer lincosamide;

    /**
     * 
     */
    private Integer polymyxin;

    /**
     * 
     */
    private Integer glycopeptide;

    /**
     * 
     */
    private Integer carbapenemY;

    /**
     * 
     */
    private Integer thirdGenerationEphalosporins;

    /**
     * 
     */
    private Integer fiveKeyArgs;

    /**
     * 
     */
    private Integer pasmidNumber;

    /**
     * 
     */
    private String plasmidList;

    /**
     * 
     */
    private Double invasiveIndex;

    /**
     * 
     */
    private Integer vfNumber;

    @TableField(exist = false)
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
        SalmonellaMeta other = (SalmonellaMeta) that;
        return (this.getStrain() == null ? other.getStrain() == null : this.getStrain().equals(other.getStrain()))
            && (this.getCollectionYear() == null ? other.getCollectionYear() == null : this.getCollectionYear().equals(other.getCollectionYear()))
            && (this.getCountry() == null ? other.getCountry() == null : this.getCountry().equals(other.getCountry()))
            && (this.getIsolationSource() == null ? other.getIsolationSource() == null : this.getIsolationSource().equals(other.getIsolationSource()))
            && (this.getHost() == null ? other.getHost() == null : this.getHost().equals(other.getHost()))
            && (this.getOneHealth() == null ? other.getOneHealth() == null : this.getOneHealth().equals(other.getOneHealth()))
            && (this.getOneHealthSecondary() == null ? other.getOneHealthSecondary() == null : this.getOneHealthSecondary().equals(other.getOneHealthSecondary()))
            && (this.getOneHealthTertiary() == null ? other.getOneHealthTertiary() == null : this.getOneHealthTertiary().equals(other.getOneHealthTertiary()))
            && (this.getSourceOfAnimalHuman() == null ? other.getSourceOfAnimalHuman() == null : this.getSourceOfAnimalHuman().equals(other.getSourceOfAnimalHuman()))
            && (this.getOriginalCopy() == null ? other.getOriginalCopy() == null : this.getOriginalCopy().equals(other.getOriginalCopy()))
            && (this.getDiseaseDetail() == null ? other.getDiseaseDetail() == null : this.getDiseaseDetail().equals(other.getDiseaseDetail()))
            && (this.getHostSpeciesClassfication() == null ? other.getHostSpeciesClassfication() == null : this.getHostSpeciesClassfication().equals(other.getHostSpeciesClassfication()))
            && (this.getSerovar() == null ? other.getSerovar() == null : this.getSerovar().equals(other.getSerovar()))
            && (this.getSubspecies1() == null ? other.getSubspecies1() == null : this.getSubspecies1().equals(other.getSubspecies1()))
            && (this.getSubspecies2() == null ? other.getSubspecies2() == null : this.getSubspecies2().equals(other.getSubspecies2()))
            && (this.getSt() == null ? other.getSt() == null : this.getSt().equals(other.getSt()))
            && (this.getArgNumber() == null ? other.getArgNumber() == null : this.getArgNumber().equals(other.getArgNumber()))
            && (this.getArgList() == null ? other.getArgList() == null : this.getArgList().equals(other.getArgList()))
            && (this.getTetracycline() == null ? other.getTetracycline() == null : this.getTetracycline().equals(other.getTetracycline()))
            && (this.getAminoglycoside() == null ? other.getAminoglycoside() == null : this.getAminoglycoside().equals(other.getAminoglycoside()))
            && (this.getBetalactam() == null ? other.getBetalactam() == null : this.getBetalactam().equals(other.getBetalactam()))
            && (this.getAmphenicol() == null ? other.getAmphenicol() == null : this.getAmphenicol().equals(other.getAmphenicol()))
            && (this.getQuinolone() == null ? other.getQuinolone() == null : this.getQuinolone().equals(other.getQuinolone()))
            && (this.getSulphonamide() == null ? other.getSulphonamide() == null : this.getSulphonamide().equals(other.getSulphonamide()))
            && (this.getTrimethoprim() == null ? other.getTrimethoprim() == null : this.getTrimethoprim().equals(other.getTrimethoprim()))
            && (this.getMacrolide() == null ? other.getMacrolide() == null : this.getMacrolide().equals(other.getMacrolide()))
            && (this.getFosfomycin() == null ? other.getFosfomycin() == null : this.getFosfomycin().equals(other.getFosfomycin()))
            && (this.getLincosamide() == null ? other.getLincosamide() == null : this.getLincosamide().equals(other.getLincosamide()))
            && (this.getPolymyxin() == null ? other.getPolymyxin() == null : this.getPolymyxin().equals(other.getPolymyxin()))
            && (this.getGlycopeptide() == null ? other.getGlycopeptide() == null : this.getGlycopeptide().equals(other.getGlycopeptide()))
            && (this.getCarbapenemY() == null ? other.getCarbapenemY() == null : this.getCarbapenemY().equals(other.getCarbapenemY()))
            && (this.getThirdGenerationEphalosporins() == null ? other.getThirdGenerationEphalosporins() == null : this.getThirdGenerationEphalosporins().equals(other.getThirdGenerationEphalosporins()))
            && (this.getFiveKeyArgs() == null ? other.getFiveKeyArgs() == null : this.getFiveKeyArgs().equals(other.getFiveKeyArgs()))
            && (this.getPasmidNumber() == null ? other.getPasmidNumber() == null : this.getPasmidNumber().equals(other.getPasmidNumber()))
            && (this.getPlasmidList() == null ? other.getPlasmidList() == null : this.getPlasmidList().equals(other.getPlasmidList()))
            && (this.getInvasiveIndex() == null ? other.getInvasiveIndex() == null : this.getInvasiveIndex().equals(other.getInvasiveIndex()))
            && (this.getVfNumber() == null ? other.getVfNumber() == null : this.getVfNumber().equals(other.getVfNumber()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getStrain() == null) ? 0 : getStrain().hashCode());
        result = prime * result + ((getCollectionYear() == null) ? 0 : getCollectionYear().hashCode());
        result = prime * result + ((getCountry() == null) ? 0 : getCountry().hashCode());
        result = prime * result + ((getIsolationSource() == null) ? 0 : getIsolationSource().hashCode());
        result = prime * result + ((getHost() == null) ? 0 : getHost().hashCode());
        result = prime * result + ((getOneHealth() == null) ? 0 : getOneHealth().hashCode());
        result = prime * result + ((getOneHealthSecondary() == null) ? 0 : getOneHealthSecondary().hashCode());
        result = prime * result + ((getOneHealthTertiary() == null) ? 0 : getOneHealthTertiary().hashCode());
        result = prime * result + ((getSourceOfAnimalHuman() == null) ? 0 : getSourceOfAnimalHuman().hashCode());
        result = prime * result + ((getOriginalCopy() == null) ? 0 : getOriginalCopy().hashCode());
        result = prime * result + ((getDiseaseDetail() == null) ? 0 : getDiseaseDetail().hashCode());
        result = prime * result + ((getHostSpeciesClassfication() == null) ? 0 : getHostSpeciesClassfication().hashCode());
        result = prime * result + ((getSerovar() == null) ? 0 : getSerovar().hashCode());
        result = prime * result + ((getSubspecies1() == null) ? 0 : getSubspecies1().hashCode());
        result = prime * result + ((getSubspecies2() == null) ? 0 : getSubspecies2().hashCode());
        result = prime * result + ((getSt() == null) ? 0 : getSt().hashCode());
        result = prime * result + ((getArgNumber() == null) ? 0 : getArgNumber().hashCode());
        result = prime * result + ((getArgList() == null) ? 0 : getArgList().hashCode());
        result = prime * result + ((getTetracycline() == null) ? 0 : getTetracycline().hashCode());
        result = prime * result + ((getAminoglycoside() == null) ? 0 : getAminoglycoside().hashCode());
        result = prime * result + ((getBetalactam() == null) ? 0 : getBetalactam().hashCode());
        result = prime * result + ((getAmphenicol() == null) ? 0 : getAmphenicol().hashCode());
        result = prime * result + ((getQuinolone() == null) ? 0 : getQuinolone().hashCode());
        result = prime * result + ((getSulphonamide() == null) ? 0 : getSulphonamide().hashCode());
        result = prime * result + ((getTrimethoprim() == null) ? 0 : getTrimethoprim().hashCode());
        result = prime * result + ((getMacrolide() == null) ? 0 : getMacrolide().hashCode());
        result = prime * result + ((getFosfomycin() == null) ? 0 : getFosfomycin().hashCode());
        result = prime * result + ((getLincosamide() == null) ? 0 : getLincosamide().hashCode());
        result = prime * result + ((getPolymyxin() == null) ? 0 : getPolymyxin().hashCode());
        result = prime * result + ((getGlycopeptide() == null) ? 0 : getGlycopeptide().hashCode());
        result = prime * result + ((getCarbapenemY() == null) ? 0 : getCarbapenemY().hashCode());
        result = prime * result + ((getThirdGenerationEphalosporins() == null) ? 0 : getThirdGenerationEphalosporins().hashCode());
        result = prime * result + ((getFiveKeyArgs() == null) ? 0 : getFiveKeyArgs().hashCode());
        result = prime * result + ((getPasmidNumber() == null) ? 0 : getPasmidNumber().hashCode());
        result = prime * result + ((getPlasmidList() == null) ? 0 : getPlasmidList().hashCode());
        result = prime * result + ((getInvasiveIndex() == null) ? 0 : getInvasiveIndex().hashCode());
        result = prime * result + ((getVfNumber() == null) ? 0 : getVfNumber().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", strain=").append(strain);
        sb.append(", collectionYear=").append(collectionYear);
        sb.append(", country=").append(country);
        sb.append(", isolationSource=").append(isolationSource);
        sb.append(", host=").append(host);
        sb.append(", oneHealth=").append(oneHealth);
        sb.append(", oneHealthSecondary=").append(oneHealthSecondary);
        sb.append(", oneHealthTertiary=").append(oneHealthTertiary);
        sb.append(", sourceOfAnimalHuman=").append(sourceOfAnimalHuman);
        sb.append(", originalCopy=").append(originalCopy);
        sb.append(", diseaseDetail=").append(diseaseDetail);
        sb.append(", hostSpeciesClassfication=").append(hostSpeciesClassfication);
        sb.append(", serovar=").append(serovar);
        sb.append(", subspecies1=").append(subspecies1);
        sb.append(", subspecies2=").append(subspecies2);
        sb.append(", st=").append(st);
        sb.append(", argNumber=").append(argNumber);
        sb.append(", argList=").append(argList);
        sb.append(", tetracycline=").append(tetracycline);
        sb.append(", aminoglycoside=").append(aminoglycoside);
        sb.append(", betalactam=").append(betalactam);
        sb.append(", amphenicol=").append(amphenicol);
        sb.append(", quinolone=").append(quinolone);
        sb.append(", sulphonamide=").append(sulphonamide);
        sb.append(", trimethoprim=").append(trimethoprim);
        sb.append(", macrolide=").append(macrolide);
        sb.append(", fosfomycin=").append(fosfomycin);
        sb.append(", lincosamide=").append(lincosamide);
        sb.append(", polymyxin=").append(polymyxin);
        sb.append(", glycopeptide=").append(glycopeptide);
        sb.append(", carbapenemY=").append(carbapenemY);
        sb.append(", thirdGenerationEphalosporins=").append(thirdGenerationEphalosporins);
        sb.append(", fiveKeyArgs=").append(fiveKeyArgs);
        sb.append(", pasmidNumber=").append(pasmidNumber);
        sb.append(", plasmidList=").append(plasmidList);
        sb.append(", invasiveIndex=").append(invasiveIndex);
        sb.append(", vfNumber=").append(vfNumber);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}