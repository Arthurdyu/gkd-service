package io.renren.modules.sys.controller.search;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.common.utils.R;
import io.renren.modules.sys.entity.ARGCountryEntropy;
import io.renren.modules.sys.entity.ARGEntropyCount;
import io.renren.modules.sys.entity.ARGHostEntropy;
import io.renren.modules.sys.entity.ARGSerovarEntropy;
import io.renren.modules.sys.service.ARGCountryEntropyService;
import io.renren.modules.sys.service.ARGEntropyCountService;
import io.renren.modules.sys.service.ARGHostEntropyService;
import io.renren.modules.sys.service.ARGSerovarEntropyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/search")
@Api(tags = "ARG国家熵值数据查询")
public class SearchController {

    @Autowired
    private ARGEntropyCountService argEntropyCountService;

    /*
     * 查询ARG熵值统计信息
     * */
    @GetMapping("/getArgEntropyCountTable")
    public R getARGEntropyList(
            @RequestParam(required = false) String arg,
            @RequestParam(required = false) Double serovarEntropy,
            @RequestParam(required = false) Integer serovarNumber,
            @RequestParam(required = false) Integer totalSerovarNumber,
            @RequestParam(required = false) Double serovarPrevalence,

            @RequestParam(required = false) Double countryEntropy,
            @RequestParam(required = false) Integer countryNumber,
            @RequestParam(required = false) Integer totalCountryNumber,
            @RequestParam(required = false) Double countryPrevalence,

            @RequestParam(required = false) Double nicheEntropy,
            @RequestParam(required = false) Integer nicheNumber,
            @RequestParam(required = false) Integer totalNicheNumber,
            @RequestParam(required = false) Double nichePrevalence,

            @RequestParam(required = false) Integer curPage,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) String sidx,
            @RequestParam(required = false) String order) {

        System.out.println("####Received curPage: " + curPage);
        System.out.println("Received limit: " + limit);
        System.out.println("Received sidx: " + sidx);
        System.out.println("Received order: " + order);

        // 构建查询参数Map
        Map<String, Object> params = new HashMap<>();
        params.put("arg", arg);
        params.put("serovarEntropy", serovarEntropy);
        params.put("serovarNumber", serovarNumber);
        params.put("totalSerovarNumber", totalSerovarNumber);
        params.put("serovarPrevalence", serovarPrevalence);

        params.put("countryEntropy", countryEntropy);
        params.put("countryNumber", countryNumber);
        params.put("totalCountryNumber", totalCountryNumber);
        params.put("countryPrevalence", countryPrevalence);

        params.put("nicheEntropy", nicheEntropy);
        params.put("nicheNumber", nicheNumber);
        params.put("totalNicheNumber", totalNicheNumber);
        params.put("nichePrevalence", nichePrevalence);

        params.put("sidx", sidx);
        params.put("order", order);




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

        // 添加调试信息
        System.out.println("Params map before query: " + params);

        // 创建Query对象并获取分页信息
        Query<ARGEntropyCount> query = new Query<>();
        IPage<ARGEntropyCount> page = query.getPage(params);

        System.out.println("Actual page size: " + page.getSize());
        System.out.println("Actual page num: " + page.getCurrent());

        // 将计算后的分页参数重新放入params中
        params.put("curPage", String.valueOf(page.getCurrent()));
        params.put("limit", String.valueOf(page.getSize()));

        PageUtils pageResult = argEntropyCountService.queryPage(params);

        return R.ok().put("data", pageResult);
    }


    @Autowired
    private ARGSerovarEntropyService argSerovarEntropyService;

    @GetMapping("/getArgSerovarEntropyTable")
    @ApiOperation("获取ARGARGSerovarEntropy数据")
    public R getARGSerovarEntropyList(
            @RequestParam(required = false) String arg,
            @RequestParam(required = false) String serovar,
            @RequestParam(required = false) Integer genomeNumberOfSerovarCarryingTheARG,
            @RequestParam(required = false) Integer totalGenomeNumberOfTheSerovar,
            @RequestParam(required = false) Double percent,
            @RequestParam(required = false) Double serovarEntropy,

            @RequestParam(required = false) Integer curPage,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) String sidx,
            @RequestParam(required = false) String order) {

        System.out.println("####Received curPage: " + curPage);
        System.out.println("Received limit: " + limit);

        //构建查询参数
        Map<String, Object> params = new HashMap<>();
        params.put("arg", arg);
        params.put("serovar", serovar);
        params.put("genomeNumberOfSerovarCarryingTheARG", genomeNumberOfSerovarCarryingTheARG);
        params.put("totalGenomeNumberOfTheSerovar", totalGenomeNumberOfTheSerovar);
        params.put("percent", percent);
        params.put("serovarEntropy", serovarEntropy);
        params.put("sidx", sidx);
        params.put("order", order);

        if(curPage != null){
            params.put("curPage", String.valueOf(curPage));
        }else {
            params.put("curPage", "1"); //默认第一页
        }
        if(limit != null){
            params.put("limit", String.valueOf(limit));
        }else {
            params.put("limit", "10");// 默认每页10条
        }

        // 添加调试信息
        System.out.println("Params map before query: " + params);

        // 创建Query对象并获取分页信息
        Query<ARGSerovarEntropy> query = new Query<>();
        IPage<ARGSerovarEntropy> page = query.getPage(params);

        System.out.println("Actual page size: " + page.getSize());
        System.out.println("Actual page num: " + page.getCurrent());

        // 将计算后的分页参数重新放入params中
        params.put("curPage", String.valueOf(page.getCurrent()));
        params.put("limit", String.valueOf(page.getSize()));

        PageUtils pageResult = argSerovarEntropyService.queryPage(params);

        return R.ok().put("data", pageResult);
    }



    @Autowired
    private ARGCountryEntropyService argCountryEntropyService;

    /*
    * 查询国家ARG熵值统计信息
    * */
    @GetMapping("/getArgCountryEntropyTable")
    @ApiOperation("获取ARG国家熵值统计数据")
    public R getARGEntropyList(
            @RequestParam(required = false) String arg,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) Integer genomeNumberOfCountryCarryingTheARG,
            @RequestParam(required = false) Integer totalGenomeNumberOfTheCountry,
            @RequestParam(required = false) Double countryPercent,
            @RequestParam(required = false) Double countryEntropy,


            @RequestParam(required = false) Integer curPage,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) String sidx,
            @RequestParam(required = false) String order) {

        System.out.println("####Received curPage: " + curPage);
        System.out.println("Received limit: " + limit);
        // 构建查询参数Map
        Map<String, Object> params = new HashMap<>();
        params.put("arg", arg);
        params.put("country", country);
        params.put("genomeNumberOfCountryCarryingTheARG", genomeNumberOfCountryCarryingTheARG);
        params.put("totalGenomeNumberOfTheCountry", totalGenomeNumberOfTheCountry);
        params.put("countryPercent", countryPercent);
        params.put("countryEntropy", countryEntropy);
        params.put("sidx", sidx);
        params.put("order", order);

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

        // 添加调试信息
        System.out.println("Params map before query: " + params);
        
        // 创建Query对象并获取分页信息
        Query<ARGCountryEntropy> query = new Query<>();
        IPage<ARGCountryEntropy> page = query.getPage(params);
        
        System.out.println("Actual page size: " + page.getSize());
        System.out.println("Actual page num: " + page.getCurrent());

        // 将计算后的分页参数重新放入params中
        params.put("curPage", String.valueOf(page.getCurrent()));
        params.put("limit", String.valueOf(page.getSize()));

        PageUtils pageResult = argCountryEntropyService.queryPage(params);

        return R.ok().put("data", pageResult);
    }


    @Autowired
    private ARGHostEntropyService argHostEntropyService;

    @GetMapping("/getArgHostEntropyTable")
    @ApiOperation("获取ARGARGHostEntropy数据")
    public R getARGHostEntropyList(
            @RequestParam(required = false) String arg,
            @RequestParam(required = false) String host,
            @RequestParam(required = false) Double hostEntropy,
            @RequestParam(required = false) Integer genomeNumberOfHostCarryingTheARG,
            @RequestParam(required = false) Integer totalGenomeNumberOfTheHost,
            @RequestParam(required = false) Double percent,
            @RequestParam(required = false) Integer curPage,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) String sidx,
            @RequestParam(required = false) String order) {
        System.out.println("####Received curPage: " + curPage);
        System.out.println("Received limit: " + limit);

        //构建查询参数
        Map<String, Object> params = new HashMap<>();
        params.put("arg", arg);
        params.put("host", host);
        params.put("genomeNumberOfHostCarryingTheARG", genomeNumberOfHostCarryingTheARG);
        params.put("totalGenomeNumberOfTheHost", totalGenomeNumberOfTheHost);
        params.put("percent", percent);
        params.put("hostEntropy", hostEntropy);
        params.put("sidx", sidx);
        params.put("order", order);

        if (curPage != null) {
            params.put("curPage", String.valueOf(curPage));
        } else {
            params.put("curPage", "1");
        }
        if (limit != null){
            params.put("limit", String.valueOf(limit));
        }else {
            params.put("limit", "10");
        }

        // 添加调试信息
        System.out.println("Params map before query: " + params);

        // 创建Query对象并获取分页信息
        Query<ARGHostEntropy> query = new Query<>();
        IPage<ARGHostEntropy> page = query.getPage(params);

        System.out.println("Actual page size: " + page.getSize());
        System.out.println("Actual page num: " + page.getCurrent());

        // 将计算后的分页参数重新放入params中
        params.put("curPage", String.valueOf(page.getCurrent()));
        params.put("limit", String.valueOf(page.getSize()));

        PageUtils pageResult = argHostEntropyService.queryPage(params);
        return R.ok().put("data", pageResult);
    }









}