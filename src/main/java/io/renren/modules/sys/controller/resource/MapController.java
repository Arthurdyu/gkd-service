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
public class MapController {

    @Autowired
    private SalmonellaMetaService salmonellaMetaService;

    @GetMapping("/getWorldMapValue")
    public R getWorldMapValue(@RequestParam(required = false) String country){
        Map<String, Object> countryCount = salmonellaMetaService.getCountryStatistics(country);

        return R.ok().put("data", countryCount);
    }
}
