package io.renren.modules.sys.controller.search;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.ARGEntropyCount;
import io.renren.common.utils.R;
import io.renren.modules.sys.service.ARGEntropyCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/search")
public class ARGEntropyController {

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


}