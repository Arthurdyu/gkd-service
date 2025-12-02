package io.renren;

import io.renren.modules.sys.entity.SalmonellaMeta;
import io.renren.modules.sys.mapper.SalmonellaMetaMapper;
import io.renren.modules.sys.service.SalmonellaMetaService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class StrainArgListTest {

    @Autowired
    private SalmonellaMetaMapper salmonellaMetaMapper;
    
    @Autowired
    private SalmonellaMetaService salmonellaMetaService;

    @Test
    public void testGetAllMetaInfo() {
        // 测试你日志中提到的菌株
        queryAndPrintStrainInfo("GCA_000008105.1");
        
        // 测试原来请求中的菌株
        //queryAndPrintStrainInfo("GCA_000006945.2");
    }
    
    private void queryAndPrintStrainInfo(String strain) {
        // 查询菌株的所有元数据信息
        SalmonellaMeta meta = salmonellaMetaMapper.selectById(strain);
        if (meta != null) {
            System.out.println("=== 菌株 " + strain + " 的完整元数据信息 ===");
            System.out.println("菌株编号: " + meta.getStrain());
            System.out.println("收集年份: " + meta.getCollectionYear());
            System.out.println("国家: " + meta.getCountry());
            System.out.println("分离源: " + meta.getIsolationSource());
            System.out.println("宿主: " + meta.getHost());
            System.out.println("One Health: " + meta.getOneHealth());
            System.out.println("One Health Secondary: " + meta.getOneHealthSecondary());
            System.out.println("One Health Tertiary: " + meta.getOneHealthTertiary());
            System.out.println("动物/人类来源: " + meta.getSourceOfAnimalHuman());
            System.out.println("原始拷贝: " + meta.getOriginalCopy());
            System.out.println("疾病详情: " + meta.getDiseaseDetail());
            System.out.println("宿主物种分类: " + meta.getHostSpeciesClassfication());
            System.out.println("血清型: " + meta.getSerovar());
            System.out.println("亚种1: " + meta.getSubspecies1());
            System.out.println("亚种2: " + meta.getSubspecies2());
            System.out.println("ST: " + meta.getSt());
            System.out.println("ARG数量: " + meta.getArgNumber());
            System.out.println("ARG列表: " + meta.getArgList());
            System.out.println("四环素类: " + meta.getTetracycline());
            System.out.println("氨基糖苷类: " + meta.getAminoglycoside());
            System.out.println("β-内酰胺类: " + meta.getBetalactam());
            System.out.println("氯霉素类: " + meta.getAmphenicol());
            System.out.println("喹诺酮类: " + meta.getQuinolone());
            System.out.println("磺胺类: " + meta.getSulphonamide());
            System.out.println("甲氧苄啶: " + meta.getTrimethoprim());
            System.out.println("大环内酯类: " + meta.getMacrolide());
            System.out.println("磷霉素: " + meta.getFosfomycin());
            System.out.println("林可酰胺类: " + meta.getLincosamide());
            System.out.println("多粘菌素: " + meta.getPolymyxin());
            System.out.println("糖肽类: " + meta.getGlycopeptide());
            System.out.println("碳青霉烯类: " + meta.getCarbapenemY());
            System.out.println("第三代头孢菌素: " + meta.getThirdGenerationEphalosporins());
            System.out.println("五个关键抗生素: " + meta.getFiveKeyArgs());
            System.out.println("质粒数量: " + meta.getPasmidNumber());
            System.out.println("质粒列表: " + meta.getPlasmidList());
            System.out.println("侵袭指数: " + meta.getInvasiveIndex());
            System.out.println("毒力因子数量: " + meta.getVfNumber());
        } else {
            System.out.println("未找到菌株 " + strain);
        }
        System.out.println(); // 添加空行分隔不同菌株的信息
    }
}