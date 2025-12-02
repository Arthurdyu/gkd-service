package io.renren.modules.sys.controller.search;

import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.service.SalmonellaArgsColumsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author yearn
 * @description ARGs信息查询接口
 * @createDate 2025-12-02
 */
@RestController
@RequestMapping("/api/salmonella-args")
public class SalmonellaArgsColumsController {

    @Autowired
    private SalmonellaArgsColumsService salmonellaArgsColumsService;

    /**
     * 分页查询ARGs信息
     * @param params 查询参数
     * @return 分页结果
     */
    @RequestMapping("/list")
    public PageUtils list(Map<String, Object> params) {
        return salmonellaArgsColumsService.queryPage(params);
    }

    /**
     * 根据STRAIN获取ARGs信息
     *
     * @param strain STRAIN编号
     * @return ARGs信息
     */
    @RequestMapping("/getArgList")
    public String getArgList(String strain) {
        return salmonellaArgsColumsService.getArgListByStrain(strain);
    }
}
