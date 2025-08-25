package io.renren.modules.sys.controller.search;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.renren.common.utils.R;
import io.renren.modules.sys.entity.SalmonellaMetaInvasive;
import io.renren.modules.sys.service.SalmonellaMetaInvasiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/search")
public class MetaController {

    @Autowired
    private SalmonellaMetaInvasiveService salmonellaMetaInvasiveService;

    @GetMapping("/getsearchmeta")
    public R getSearchMeta(
            @RequestParam("STRAIN") String strain,
            @RequestParam(value = "Subspecies", required = false) String subspecies,
            @RequestParam(value = "Serovar", required = false) String serovar,
            @RequestParam(value = "ST", required = false) String st,
            @RequestParam(value = "Isolation Source", required = false) String isolationSource,
            @RequestParam(value = "Host", required = false) String host,
            @RequestParam(value = "Collection Year", required = false) String collectionYear,
            @RequestParam(value = "Country", required = false) String country,
            @RequestParam(value = "One Health", required = false) String oneHealth,
            @RequestParam(value = "One Health 2", required = false) String oneHealth2,
            @RequestParam(value = "One Health 3", required = false) String oneHealth3,
            @RequestParam(value = "ARG_NUM", required = false) Integer argNum,
            @RequestParam(value = "VF_NUM", required = false) Integer vfNum,
            @RequestParam(value = "Invasive", required = false) String invasive){


        // 构建查询条件
        QueryWrapper<SalmonellaMetaInvasive> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("STRAIN", strain); // 根据菌株名查询

        // 添加可选查询条件
//        if (subspecies != null) queryWrapper.eq("subspecies1", subspecies);
//        if (serovar != null) queryWrapper.eq("serovar", serovar);
//        if (st != null) queryWrapper.eq("st", st);
//        //if (isolationSource != null) queryWrapper.eq("isolationSource", isolationSource);
//        if (host != null) queryWrapper.eq("host", host);
//        if (collectionYear != null) queryWrapper.eq("collectionYear", collectionYear);
//        if (country != null) queryWrapper.eq("country", country);
//        if (oneHealth != null) queryWrapper.eq("oneHealth", oneHealth);
//        if (oneHealth2 != null) queryWrapper.eq("oneHealth2", oneHealth2);
//        if (oneHealth3 != null) queryWrapper.eq("oneHealth3", oneHealth3);
//        if (argNum != null) queryWrapper.eq("argNumfound", argNum);
//        if (vfNum != null) queryWrapper.eq("vfsNumfound", vfNum);
//        if (invasive != null) queryWrapper.eq("invasive", invasive);

        // 执行查询
        SalmonellaMetaInvasive result = salmonellaMetaInvasiveService.getOne(queryWrapper);

        // 构建返回数据
        if (result == null) {
            return R.error("未找到对应的基因组meta信息");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("STRAIN", result.getStrain());
        data.put("Subspecies", result.getSubspecies1());
        data.put("Serovar", result.getSerovar());
        data.put("ST", result.getSt());
        data.put("Isolation Source", result.getIsolationSource());
        data.put("Host", result.getHost());
        data.put("One Health", result.getOneHealth());
        data.put("One Health 2", result.getOneHealth2());
        data.put("One Health 3", result.getOneHealth3());
        data.put("Country", result.getCountry());
        data.put("Collection Year", result.getCollectionYear());
        data.put("ARG_NUM", result.getArgNumfound());
        data.put("VF_NUM", result.getVfsNumfound());
        data.put("Invasive", result.getInvasive());

        return R.ok().put("data", data);
    }
}

