package io.renren.modules.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.SalmonellaArgsColums;

import java.util.Map;

/**
 * @author yearn
 * @description 服务接口
 * @createDate 2025-12-02
 */
public interface SalmonellaArgsColumsService extends IService<SalmonellaArgsColums> {
    
    /**
     * 根据strain获取ARG列表
     * @param strain 菌株编号
     * @return ARG列表
     */
    String getArgListByStrain(String strain);

    PageUtils queryPage(Map<String, Object> params);
}
