package io.renren.modules.sys.controller.search;

import io.renren.common.utils.PageUtils;
import io.renren.common.utils.R;
import io.renren.modules.sys.service.ARGHostEntropyService;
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
@Api(tags = "ARGARGHostEntropy数据查询")
public class ARGHostEntropyController  {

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
            @RequestParam(required = false) Integer limit) {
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

        PageUtils page = argHostEntropyService.queryPage(params);
        return R.ok().put("data", page);
    }
}
