package io.renren.modules.sys.controller.search;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.R;
import io.renren.modules.sys.entity.SalmonellaMeta;
import io.renren.modules.sys.service.SalmonellaMetaService;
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
    private SalmonellaMetaService salmonellaMetaService;

    /*
    * 查询meta信息
    * */
    @GetMapping("/getMetaTable")
    public R getSearchMeta(
            @RequestParam(required = false) String strain,
            @RequestParam(required = false) String subspecies,
            @RequestParam(required = false) String serovar,
            @RequestParam(required = false) String st,
            @RequestParam(required = false) String isolationSource,
            @RequestParam(required = false) String host,
            @RequestParam(required = false) String collectionYear,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String oneHealth,
            @RequestParam(required = false) String oneHealth2,
            @RequestParam(required = false) String oneHealth3,
            @RequestParam(required = false) String argList,
            @RequestParam(required = false) String plasmidList,
            @RequestParam(required = false) Integer argNumber,
            @RequestParam(required = false) Integer vfNumber,
            @RequestParam(required = false) String invasive,
            @RequestParam Integer curPage,
            @RequestParam Integer limit,
            @RequestParam(required = false) String sidx,
            @RequestParam(required = false) String order) {

        System.out.println("####Received curPage: " + curPage);
        System.out.println("Received limit: " + limit);
        // 构建查询参数Map
        Map<String, Object> params = new HashMap<>();
        params.put("strain", strain);
        params.put("subspecies", subspecies);
        params.put("serovar", serovar);
        params.put("st", st);
        params.put("isolationSource", isolationSource);
        params.put("host", host);
        params.put("collectionYear", collectionYear);
        params.put("country", country);
        params.put("oneHealth", oneHealth);
        params.put("oneHealth2", oneHealth2);
        params.put("oneHealth3", oneHealth3);
        params.put("argList", argList);
        params.put("plasmidList", plasmidList);
        params.put("argNumber", argNumber);
        params.put("vfNumber", vfNumber);
        params.put("invasive", invasive);
        params.put("curPage", String.valueOf(curPage));
        params.put("limit", String.valueOf(limit));
        params.put("sidx", sidx);
        params.put("order", order);

        PageUtils page = salmonellaMetaService.queryPage(params);

        return R.ok().put("data", page);
    }


    /*
    * 查询耐药基因列表
    * */
    @GetMapping("/getArgList")
    public R getArgList(@RequestParam(required = true) String strain){

        String arg = salmonellaMetaService.getArgList(strain);

        return R.ok().put("data", arg);
    }

    @GetMapping("/getPlasmidList")
    public R getPlasmidList(@RequestParam(required = true) String strain){

        String pladmid = salmonellaMetaService.getPlasmidList(strain);

        return R.ok().put("data", pladmid);
    }
}
