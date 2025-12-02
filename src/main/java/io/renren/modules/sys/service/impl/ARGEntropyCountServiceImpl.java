package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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

        // 添加调试日志
        System.out.println("Service received params: " + params);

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

        // 添加排序支持
        String sidx = (String) params.get("sidx");
        String order = (String) params.get("order");
    
        System.out.println("Sorting params - sidx: " + sidx + ", order: " + order);
    
        if (StringUtils.isNotBlank(sidx) && StringUtils.isNotBlank(order)) {
            // 将Java字段名转换为数据库字段名
            String dbColumn = convertToDatabaseColumn(sidx);
            if ("asc".equalsIgnoreCase(order)) {
                wrapper.orderByAsc(dbColumn);
                System.out.println("Applied ascending sort by: " + dbColumn);
            } else {
                wrapper.orderByDesc(dbColumn);
                System.out.println("Applied descending sort by: " + dbColumn);
            }
        } else {
            // 默认按arg字段升序排序
            wrapper.orderByAsc("arg");
            System.out.println("Applied default sort by: arg");
        }

        // 获取分页参数
        IPage<ARGEntropyCount> pageParam = new Query<ARGEntropyCount>().getPage(params);
    
        // 对于大数据量导出场景，直接使用自定义分页查询
        if (pageParam.getSize() > 1000) {
            // 创建新的分页对象，避免MyBatis Plus插件的限制
            Page<ARGEntropyCount> customPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), true);
            IPage<ARGEntropyCount> page = this.argEntropyCountMapper.selectPage(customPage, wrapper);
            return new PageUtils(page);
        } else {
            //分页查询
            IPage<ARGEntropyCount> page = this.page(
                    pageParam,
                    wrapper
            );
            return new PageUtils(page);
        }
    }

    /**
     * 将Java字段名转换为数据库字段名
     * @param javaField Java字段名
     * @return 数据库字段名
     */
    private String convertToDatabaseColumn(String javaField) {
        switch (javaField) {
            case "arg":
                return "arg";
            case "countryEntropy":
                return "country_entropy";
            case "countryNumber":
                return "country_number";
            case "countryPrevalence":
                return "country_prevalence";
            case "nicheEntropy":
                return "niche_entropy";
            case "nicheNumber":
                return "niche_number";
            case "nichePrevalence":
                return "niche_prevalence";
            case "serovarEntropy":
                return "serovar_entropy";
            case "serovarNumber":
                return "serovar_number";
            case "serovarPrevalence":
                return "serovar_prevalence";
            case "totalCountryNumber":
                return "total_country_number";
            case "totalNicheNumber":
                return "total_niche_number";
            case "totalSerovarNumber":
                return "total_serovar_number";
            default:
                // 对于不在映射表中的字段，尝试将其从驼峰命名转换为下划线命名
                return javaField.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
        }
    }
}