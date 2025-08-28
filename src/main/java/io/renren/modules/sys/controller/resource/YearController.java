package io.renren.modules.sys.controller.resource;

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
 * 步骤
 * 1.写controller
 * 2.在controller调用service
 * 3.在service调用mapper
 **/
@RestController
@RequestMapping("/resource")
public class YearController {

    @Autowired
    private SalmonellaMetaService salmonellaMetaService;

    @GetMapping("/getSequencesNumberPerYear")
    public R getSequencesNumberPerYear(@RequestParam(required = false) String year){
        Map<String, Object> numberPerYear = salmonellaMetaService.getYearStatistics(year);

        return R.ok().put("data", numberPerYear);
    }
}
