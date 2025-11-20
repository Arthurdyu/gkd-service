package io.renren.modules.sys.controller.search;

import io.renren.common.annotation.SysLog;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.R;
import io.renren.modules.sys.service.ARGCountryEntropyService;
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
@Api(tags = "ARG 血清型 entropy 数据查询")
public class ARGSerovarEntropyController {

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
            @RequestParam(required = false) Integer limit) {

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

        PageUtils page = argSerovarEntropyService.queryPage(params);

        return R.ok().put("data", page);


    }

}
