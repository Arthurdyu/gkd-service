package io.renren.modules.sys.controller.search;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.ARGHostEntropy;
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