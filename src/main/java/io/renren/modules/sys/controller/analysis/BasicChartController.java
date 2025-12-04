package io.renren.modules.sys.controller.analysis;

import io.renren.common.utils.R;
import io.renren.modules.sys.service.SalmonellaMetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 宿主Host控制器
 * 步骤
 * 1.写controller
 * 2.在controller调用service
 * 3.在service调用mapper
 **/
@RestController
@RequestMapping("/analysis")
public class BasicChartController {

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
}