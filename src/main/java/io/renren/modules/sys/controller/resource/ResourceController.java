package io.renren.modules.sys.controller.resource;

import io.renren.common.utils.PageUtils;
import io.renren.common.utils.R;
import io.renren.modules.sys.service.SalmonellaMetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 宿主Host控制器
 * 步骤
 * 1.写controller
 * 2.在controller调用service
 * 3.在service调用mapper
 **/
@RestController
@RequestMapping("/resource")
public class ResourceController {

    @Autowired
    private SalmonellaMetaService salmonellaMetaService;
    /**
     * 获取宿主统计信息
     * @param host 宿主参数
     * @return 宿主统计信息
     */
    @GetMapping("/getHostList")
    public R getHostStatistics(@RequestParam(required = false) String host) {
        Map<String, Object> numberHost = salmonellaMetaService.getHostStatistics(host);
        return R.ok().put("data", numberHost);
    }

    @GetMapping("/getWorldMapValue")
    public R getWorldMapValue(
            @RequestParam(required = false) String[] country,
            @RequestParam(required = false) String[] serovar,
            @RequestParam(required = false) String[] st,
            @RequestParam(required = false) String[] host,
            @RequestParam(required = false) String[] onehealth,
            @RequestParam(required = false) String yearStart,
            @RequestParam(required = false) String yearEnd) {

        // 创建参数映射
        Map<String, Object> params = new HashMap<>();
        params.put("country", country);
        params.put("serovar", serovar);
        params.put("st", st);
        params.put("host", host);
        params.put("oneHealth", onehealth);
        params.put("yearStart", yearStart);
        params.put("yearEnd", yearEnd);

        Map<String, Object> countryCount = salmonellaMetaService.getCountryStatistics(params);

        return R.ok().put("data", countryCount);
    }

    /*
     * 每年基因组测序量
     * */
    @GetMapping("/getSequencesNumberPerYear")
    public R getSequencesNumberPerYear(@RequestParam(required = false) String year){
        Map<String, Object> numberPerYear = salmonellaMetaService.getYearStatistics(year);

        return R.ok().put("data", numberPerYear);
    }

    /*
     * 血清型饼图
     * */
    @GetMapping("/getSerovarPiechart")
    public R getSerovarPiechart(@RequestParam(required = false) String serovar){
        Map<String, Object> numberSerovar = salmonellaMetaService.getSerovarStatistics(serovar);

        return R.ok().put("data", numberSerovar);
    }


    /*
     * ST型饼图
     * */
    @GetMapping("/getSTPiechart")
    public R getSTPiechart(@RequestParam(required = false) String ST){
        Map<String, Object> numberST = salmonellaMetaService.getSTStatistics(ST);

        return R.ok().put("data", numberST);
    }

    /*
     * 血清型-ST型桑基图
     * */
    @GetMapping("/getSerovarSTCorrespondence")
    public R getSerovarSTCorrespondence(@RequestParam(required = false) String serovar,
                                        @RequestParam(required = false) String st,
                                        @RequestParam(required = false) Integer number){

        Map<String, Object> result = salmonellaMetaService.getSerovarSTCorrespondenceData(serovar, st, number);
        return R.ok().put("data", result);
    }


    /*
     * meta信息表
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
            @RequestParam(required = false) Integer curPage,
            @RequestParam(required = false) Integer limit,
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
        
        // 处理分页参数，默认值分别为1和10
        if (curPage != null) {
            params.put("curPage", String.valueOf(curPage));
        } else {
            params.put("curPage", "1"); // 默认第一页
        }
        if (limit != null) {
            params.put("limit", String.valueOf(limit));
        } else {
            params.put("limit", "10"); // 默认每页10条
        }
        
        params.put("sidx", sidx);
        params.put("order", order);

        PageUtils page = salmonellaMetaService.queryPage(params);

        return R.ok().put("data", page);
    }


    /*
     * 查询耐药基因列表
     * */
    @GetMapping("/getArgList")
    public R getArgList(@RequestParam(required = false) String strain){

        String arg = salmonellaMetaService.getArgList(strain);

        return R.ok().put("data", arg);
    }

    @GetMapping("/getPlasmidList")
    public R getPlasmidList(@RequestParam(required = false) String strain){

        String pladmid = salmonellaMetaService.getPlasmidList(strain);

        return R.ok().put("data", pladmid);
    }


}