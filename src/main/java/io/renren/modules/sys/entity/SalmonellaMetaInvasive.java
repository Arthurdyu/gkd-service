package io.renren.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @TableName salmonella_meta_invasive
 */
@TableName(value ="salmonella_meta_invasive")
public class SalmonellaMetaInvasive implements Serializable {
    /**
     *
     */
    @TableId
    private String strain;

    /**
     *
     */
    @TableField("Isolation Source")
    private String isolationSource;

    /**
     *
     */
    private String host;

    /**
     *
     */
    @TableField("ONE Health")
    private String oneHealth;

    /**
     *
     */
    @TableField("ONE Health_2")
    private String oneHealth2;

    /**
     *
     */
    @TableField("ONE Health_3")
    private String oneHealth3;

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
    private String hostSpeciesClassification;

    /**
     *
     */
    @TableField("Collection Year")
    private String collectionYear;

    /**
     *
     */
    private String country;

    /**
     *
     */
    private String serovar;

    /**
     *
     */
    private String subspecies1;

    /**
     *
     */
    private String subspecies2;

    /**
     *
     */
    private String st;

    /**
     *
     */
    @TableField("ARG_NUMFOUND")
    private Integer argNumfound;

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
    private Integer betaLactam;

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
    private Integer threeGc;

    /**
     *
     */
    private Integer fiveKeyArgs;

    /**
     *
     */
    private String file;

    /**
     *
     */
    private String gastro;

    /**
     *
     */
    private String invasive;

    /**
     *
     */
    private Integer qcnum;

    /**
     *
     */
    @TableField("VFs_NUMFOUND")
    private String vfsNumfound;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null || getClass() != that.getClass()) {
            return false;
        }
        SalmonellaMetaInvasive other = (SalmonellaMetaInvasive) that;
        return Objects.equals(strain, other.strain)
            && Objects.equals(isolationSource, other.isolationSource)
            && Objects.equals(host, other.host)
            && Objects.equals(oneHealth, other.oneHealth)
            && Objects.equals(oneHealth2, other.oneHealth2)
            && Objects.equals(oneHealth3, other.oneHealth3)
            && Objects.equals(sourceOfAnimalHuman, other.sourceOfAnimalHuman)
            && Objects.equals(originalCopy, other.originalCopy)
            && Objects.equals(hostSpeciesClassification, other.hostSpeciesClassification)
            && Objects.equals(collectionYear, other.collectionYear)
            && Objects.equals(country, other.country)
            && Objects.equals(serovar, other.serovar)
            && Objects.equals(subspecies1, other.subspecies1)
            && Objects.equals(subspecies2, other.subspecies2)
            && Objects.equals(st, other.st)
            && Objects.equals(argNumfound, other.argNumfound)
            && Objects.equals(tetracycline, other.tetracycline)
            && Objects.equals(aminoglycoside, other.aminoglycoside)
            && Objects.equals(betaLactam, other.betaLactam)
            && Objects.equals(amphenicol, other.amphenicol)
            && Objects.equals(quinolone, other.quinolone)
            && Objects.equals(sulphonamide, other.sulphonamide)
            && Objects.equals(trimethoprim, other.trimethoprim)
            && Objects.equals(macrolide, other.macrolide)
            && Objects.equals(fosfomycin, other.fosfomycin)
            && Objects.equals(lincosamide, other.lincosamide)
            && Objects.equals(polymyxin, other.polymyxin)
            && Objects.equals(glycopeptide, other.glycopeptide)
            && Objects.equals(carbapenemY, other.carbapenemY)
            && Objects.equals(threeGc, other.threeGc)
            && Objects.equals(fiveKeyArgs, other.fiveKeyArgs)
            && Objects.equals(file, other.file)
            && Objects.equals(gastro, other.gastro)
            && Objects.equals(invasive, other.invasive)
            && Objects.equals(qcnum, other.qcnum)
            && Objects.equals(vfsNumfound, other.vfsNumfound);
    }

    @Override
    public int hashCode() {
        return Objects.hash(strain, isolationSource, host, oneHealth, oneHealth2, oneHealth3,
            sourceOfAnimalHuman, originalCopy, hostSpeciesClassification, collectionYear,
            country, serovar, subspecies1, subspecies2, st, argNumfound, tetracycline,
            aminoglycoside, betaLactam, amphenicol, quinolone, sulphonamide, trimethoprim,
            macrolide, fosfomycin, lincosamide, polymyxin, glycopeptide, carbapenemY,
            threeGc, fiveKeyArgs, file, gastro, invasive, qcnum, vfsNumfound);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", strain=").append(strain);
        sb.append(", isolationSource=").append(isolationSource);
        sb.append(", host=").append(host);
        sb.append(", oneHealth=").append(oneHealth);
        sb.append(", oneHealth2=").append(oneHealth2);
        sb.append(", oneHealth3=").append(oneHealth3);
        sb.append(", sourceOfAnimalHuman=").append(sourceOfAnimalHuman);
        sb.append(", originalCopy=").append(originalCopy);
        sb.append(", hostSpeciesClassification=").append(hostSpeciesClassification);
        sb.append(", collectionYear=").append(collectionYear);
        sb.append(", country=").append(country);
        sb.append(", serovar=").append(serovar);
        sb.append(", subspecies1=").append(subspecies1);
        sb.append(", subspecies2=").append(subspecies2);
        sb.append(", st=").append(st);
        sb.append(", argNumfound=").append(argNumfound);
        sb.append(", tetracycline=").append(tetracycline);
        sb.append(", aminoglycoside=").append(aminoglycoside);
        sb.append(", betaLactam=").append(betaLactam);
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
        sb.append(", threeGc=").append(threeGc);
        sb.append(", fiveKeyArgs=").append(fiveKeyArgs);
        sb.append(", file=").append(file);
        sb.append(", gastro=").append(gastro);
        sb.append(", invasive=").append(invasive);
        sb.append(", qcnum=").append(qcnum);
        sb.append(", vfsNumfound=").append(vfsNumfound);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }

    // Getters and Setters
    public String getStrain() {
        return strain;
    }

    public void setStrain(String strain) {
        this.strain = strain;
    }

    public String getIsolationSource() {
        return isolationSource;
    }

    public void setIsolationSource(String isolationSource) {
        this.isolationSource = isolationSource;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getOneHealth() {
        return oneHealth;
    }

    public void setOneHealth(String oneHealth) {
        this.oneHealth = oneHealth;
    }

    public String getOneHealth2() {
        return oneHealth2;
    }

    public void setOneHealth2(String oneHealth2) {
        this.oneHealth2 = oneHealth2;
    }

    public String getOneHealth3() {
        return oneHealth3;
    }

    public void setOneHealth3(String oneHealth3) {
        this.oneHealth3 = oneHealth3;
    }

    public String getSourceOfAnimalHuman() {
        return sourceOfAnimalHuman;
    }

    public void setSourceOfAnimalHuman(String sourceOfAnimalHuman) {
        this.sourceOfAnimalHuman = sourceOfAnimalHuman;
    }

    public String getOriginalCopy() {
        return originalCopy;
    }

    public void setOriginalCopy(String originalCopy) {
        this.originalCopy = originalCopy;
    }

    public String getHostSpeciesClassification() {
        return hostSpeciesClassification;
    }

    public void setHostSpeciesClassification(String hostSpeciesClassification) {
        this.hostSpeciesClassification = hostSpeciesClassification;
    }

    public String getCollectionYear() {
        return collectionYear;
    }

    public void setCollectionYear(String collectionYear) {
        this.collectionYear = collectionYear;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSerovar() {
        return serovar;
    }

    public void setSerovar(String serovar) {
        this.serovar = serovar;
    }

    public String getSubspecies1() {
        return subspecies1;
    }

    public void setSubspecies1(String subspecies1) {
        this.subspecies1 = subspecies1;
    }

    public String getSubspecies2() {
        return subspecies2;
    }

    public void setSubspecies2(String subspecies2) {
        this.subspecies2 = subspecies2;
    }

    public String getSt() {
        return st;
    }

    public void setSt(String st) {
        this.st = st;
    }

    public Integer getArgNumfound() {
        return argNumfound;
    }

    public void setArgNumfound(Integer argNumfound) {
        this.argNumfound = argNumfound;
    }

    public Integer getTetracycline() {
        return tetracycline;
    }

    public void setTetracycline(Integer tetracycline) {
        this.tetracycline = tetracycline;
    }

    public Integer getAminoglycoside() {
        return aminoglycoside;
    }

    public void setAminoglycoside(Integer aminoglycoside) {
        this.aminoglycoside = aminoglycoside;
    }

    public Integer getBetaLactam() {
        return betaLactam;
    }

    public void setBetaLactam(Integer betaLactam) {
        this.betaLactam = betaLactam;
    }

    public Integer getAmphenicol() {
        return amphenicol;
    }

    public void setAmphenicol(Integer amphenicol) {
        this.amphenicol = amphenicol;
    }

    public Integer getQuinolone() {
        return quinolone;
    }

    public void setQuinolone(Integer quinolone) {
        this.quinolone = quinolone;
    }

    public Integer getSulphonamide() {
        return sulphonamide;
    }

    public void setSulphonamide(Integer sulphonamide) {
        this.sulphonamide = sulphonamide;
    }

    public Integer getTrimethoprim() {
        return trimethoprim;
    }

    public void setTrimethoprim(Integer trimethoprim) {
        this.trimethoprim = trimethoprim;
    }

    public Integer getMacrolide() {
        return macrolide;
    }

    public void setMacrolide(Integer macrolide) {
        this.macrolide = macrolide;
    }

    public Integer getFosfomycin() {
        return fosfomycin;
    }

    public void setFosfomycin(Integer fosfomycin) {
        this.fosfomycin = fosfomycin;
    }

    public Integer getLincosamide() {
        return lincosamide;
    }

    public void setLincosamide(Integer lincosamide) {
        this.lincosamide = lincosamide;
    }

    public Integer getPolymyxin() {
        return polymyxin;
    }

    public void setPolymyxin(Integer polymyxin) {
        this.polymyxin = polymyxin;
    }

    public Integer getGlycopeptide() {
        return glycopeptide;
    }

    public void setGlycopeptide(Integer glycopeptide) {
        this.glycopeptide = glycopeptide;
    }

    public Integer getCarbapenemY() {
        return carbapenemY;
    }

    public void setCarbapenemY(Integer carbapenemY) {
        this.carbapenemY = carbapenemY;
    }

    public Integer getThreeGc() {
        return threeGc;
    }

    public void setThreeGc(Integer threeGc) {
        this.threeGc = threeGc;
    }

    public Integer getFiveKeyArgs() {
        return fiveKeyArgs;
    }

    public void setFiveKeyArgs(Integer fiveKeyArgs) {
        this.fiveKeyArgs = fiveKeyArgs;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getGastro() {
        return gastro;
    }

    public void setGastro(String gastro) {
        this.gastro = gastro;
    }

    public String getInvasive() {
        return invasive;
    }

    public void setInvasive(String invasive) {
        this.invasive = invasive;
    }

    public Integer getQcnum() {
        return qcnum;
    }

    public void setQcnum(Integer qcnum) {
        this.qcnum = qcnum;
    }

    public String getVfsNumfound() {
        return vfsNumfound;
    }

    public void setVfsNumfound(String vfsNumfound) {
        this.vfsNumfound = vfsNumfound;
    }
}
