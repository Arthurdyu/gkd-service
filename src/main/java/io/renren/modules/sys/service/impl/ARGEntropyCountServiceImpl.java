package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.ARGEntropyCount;
import io.renren.modules.sys.service.ARGEntropyCountService;
import io.renren.modules.sys.mapper.ARGEntropyCountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
* @author yearn
* @description 针对表【arg_entropy_count】的数据库操作Service实现
* @createDate 2025-11-03
*/
@Service
public class ARGEntropyCountServiceImpl extends ServiceImpl<ARGEntropyCountMapper, ARGEntropyCount>
    implements ARGEntropyCountService {

    @Autowired
    private ARGEntropyCountMapper argEntropyCountMapper;

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        // 获取查询参数
        String arg = (String) params.get("arg");
        Double countryEntropy = (Double) params.get("countryEntropy");
        Integer countryNumber = (Integer) params.get("countryNumber");
        Double countryPrevalence = (Double) params.get("countryPrevalence");
        Double nicheEntropy = (Double) params.get("nicheEntropy");
        Integer nicheNumber = (Integer) params.get("nicheNumber");
        Double nichePrevalence = (Double) params.get("nichePrevalence");
        Double serovarEntropy = (Double) params.get("serovarEntropy");
        Integer serovarNumber = (Integer) params.get("serovarNumber");
        Double serovarPrevalence = (Double) params.get("serovarPrevalence");
        Integer totalCountryNumber = (Integer) params.get("totalCountryNumber");
        Integer totalNicheNumber = (Integer) params.get("totalNicheNumber");
        Integer totalSerovarNumber = (Integer) params.get("totalSerovarNumber");

        // 确保分页参数存在
        if (!params.containsKey("curPage") || params.get("curPage") == null) {
            params.put("curPage", "1");
        }
        if (!params.containsKey("limit") || params.get("limit") == null) {
            params.put("limit", "10");
        }

        // 构建查询条件
        QueryWrapper<ARGEntropyCount> wrapper = new QueryWrapper<>();

        // 字符串类型的模糊查询
        if (StringUtils.isNotBlank(arg)) {
            wrapper.like("arg", arg);
        }

        // 数值类型的精确查询
        if (countryEntropy != null) {
            wrapper.eq("country_entropy", countryEntropy);
        }

        if (countryNumber != null) {
            wrapper.eq("country_number", countryNumber);
        }

        if (countryPrevalence != null) {
            wrapper.eq("country_prevalence", countryPrevalence);
        }

        if (nicheEntropy != null) {
            wrapper.eq("niche_entropy", nicheEntropy);
        }

        if (nicheNumber != null) {
            wrapper.eq("niche_number", nicheNumber);
        }

        if (nichePrevalence != null) {
            wrapper.eq("niche_prevalence", nichePrevalence);
        }

        if (serovarEntropy != null) {
            wrapper.eq("serovar_entropy", serovarEntropy);
        }

        if (serovarNumber != null) {
            wrapper.eq("serovar_number", serovarNumber);
        }

        if (serovarPrevalence != null) {
            wrapper.eq("serovar_prevalence", serovarPrevalence);
        }

        if (totalCountryNumber != null) {
            wrapper.eq("total_country_number", totalCountryNumber);
        }

        if (totalNicheNumber != null) {
            wrapper.eq("total_niche_number", totalNicheNumber);
        }

        if (totalSerovarNumber != null) {
            wrapper.eq("total_serovar_number", totalSerovarNumber);
        }

        //分页查询
        IPage<ARGEntropyCount> page = this.page(
                new Query<ARGEntropyCount>().getPage(params),
                wrapper
        );
        return new PageUtils(page);
    }
}