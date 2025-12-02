package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.SalmonellaArgsColums;
import io.renren.modules.sys.mapper.SalmonellaArgsColumsMapper;
import io.renren.modules.sys.service.SalmonellaArgsColumsService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author yearn
 * @description 服务实现类
 * @createDate 2025-12-02
 */
@Service
public class SalmonellaArgsColumsServiceImpl extends ServiceImpl<SalmonellaArgsColumsMapper, SalmonellaArgsColums>
        implements SalmonellaArgsColumsService {
    @Override
    public String getArgListByStrain(String strain) {
        return "";
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        return null;
    }
}
