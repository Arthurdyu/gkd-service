package io.renren.modules.sys.controller.resource;

import io.renren.common.utils.R;
import io.renren.modules.sys.service.SalmonellaMetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/resource")
public class STController {

    @Autowired
    private SalmonellaMetaService salmonellaMetaService;

    @GetMapping("/getSTPiechart")
    public R getSequencesNumberPerYear(@RequestParam(required = false) String ST){
        Map<String, Object> numberST = salmonellaMetaService.getSTStatistics(ST);

        return R.ok().put("data", numberST);
    }
}
