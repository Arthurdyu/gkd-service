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


@RestController
@RequestMapping("/resource")
public class MapController {

    @Autowired
    private SalmonellaMetaService salmonellaMetaService;

    @GetMapping("/getWorldMapValue")
    public R getWorldMapValue(
            @RequestParam(required = false) String[] country,
            @RequestParam(required = false) String[] serovar,
            @RequestParam(required = false) String[] st,
            @RequestParam(required = false) String[] host,
            @RequestParam(required = false) String[] onehealth,
            @RequestParam(required = false) String yearStart,
            @RequestParam(required = false) String yearEnd) {

        // 创建参数映射
        Map<String, Object> params = new HashMap<>();
        params.put("country", country);
        params.put("serovar", serovar);
        params.put("st", st);
        params.put("host", host);
        params.put("oneHealth", onehealth);
        params.put("yearStart", yearStart);
        params.put("yearEnd", yearEnd);

        Map<String, Object> countryCount = salmonellaMetaService.getCountryStatistics(params);

        return R.ok().put("data", countryCount);
    }
}
