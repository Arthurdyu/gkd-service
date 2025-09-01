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
public class SerovarSTCorrespondence {
    @Autowired
    private SalmonellaMetaService salmonellaMetaService;

    @GetMapping("/getSerovarSTCorrespondence")
    public R getSerovarSTCorrespondence(@RequestParam(required = false) String serovar,
                                       @RequestParam(required = false) String st,
                                       @RequestParam(required = false) Integer number){

        Map<String, Object> result = salmonellaMetaService.getSerovarSTCorrespondenceData(serovar, st, number);
        return R.ok().put("data", result);
    }
}
