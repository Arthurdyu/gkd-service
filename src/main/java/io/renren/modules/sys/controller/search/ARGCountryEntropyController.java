package io.renren.modules.sys.controller.search;

import io.renren.common.annotation.SysLog;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.R;
import io.renren.modules.sys.service.ARGCountryEntropyService;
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
public class ARGCountryEntropyController {

    @Autowired
    private ARGCountryEntropyService argCountryEntropyService;

    /*
    * 查询ARG熵值统计信息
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
            @RequestParam(required = false) Integer limit) {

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

        PageUtils page = argCountryEntropyService.queryPage(params);

        return R.ok().put("data", page);
    }


}