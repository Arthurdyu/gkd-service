package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.ARGCountryEntropy;
import io.renren.modules.sys.mapper.ARGCountryEntropyMapper;
import io.renren.modules.sys.service.ARGCountryEntropyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
* @author
* @description 针对表【arg_country_combination】的数据库操作Service实现
* @createDate 2025-11-03
*/
@Service
public class ARGCountryEntropyServiceImpl extends ServiceImpl<ARGCountryEntropyMapper, ARGCountryEntropy>
    implements ARGCountryEntropyService {

    @Autowired
    private ARGCountryEntropyMapper argCountryEntropyMapper;

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        // 获取查询参数
        String arg = (String) params.get("arg");
        String country = (String) params.get("country");
        Integer genomeNumberOfCountryCarryingTheARG = (Integer) params.get("genomeNumberOfCountryCarryingTheARG");
        Integer totalGenomeNumberOfTheCountry = (Integer) params.get("totalGenomeNumberOfTheCountry");
        Double countryPercent = (Double) params.get("countryPercent");
        Double countryEntropy = (Double) params.get("countryEntropy");

        // 构建查询条件
        QueryWrapper<ARGCountryEntropy> wrapper = new QueryWrapper<>();

        // 字符串类型的模糊查询, columnnName 是数据库字段名，要保持一致,但大小写不敏感
        if (StringUtils.isNotBlank(arg)) {
            wrapper.like("arg", arg);
        }

        if (country != null && !country.isEmpty()){
            wrapper.eq("country", country);
        }
        if (genomeNumberOfCountryCarryingTheARG != null){
            wrapper.eq("Genome_number_of_country_carrying_the_ARG", genomeNumberOfCountryCarryingTheARG);
        }
        if (totalGenomeNumberOfTheCountry != null){
            wrapper.eq("Total_genome_number_of_the_country", totalGenomeNumberOfTheCountry);
        }
        if (countryPercent != null){
            wrapper.eq("Percent", countryPercent);
        }
        if (countryEntropy != null){
            wrapper.eq("Country_Entropy", countryEntropy);
        }

        // 添加排序支持
        String sidx = (String) params.get("sidx");
        String order = (String) params.get("order");
        
        if (StringUtils.isNotBlank(sidx) && StringUtils.isNotBlank(order)) {
            if ("asc".equalsIgnoreCase(order)) {
                wrapper.orderByAsc(sidx);
            } else {
                wrapper.orderByDesc(sidx);
            }
        }

        // 获取分页参数
        IPage<ARGCountryEntropy> pageParam = new Query<ARGCountryEntropy>().getPage(params);
        
        System.out.println("Service - Requested page size: " + pageParam.getSize());
        System.out.println("Service - Requested page num: " + pageParam.getCurrent());
        
        // 对于大数据量导出场景，直接使用自定义分页查询
        if (pageParam.getSize() > 1000) {
            System.out.println("Service - Using custom page handling for large dataset");
            // 创建新的分页对象，避免MyBatis Plus插件的限制
            Page<ARGCountryEntropy> customPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), false);
            System.out.println("Service - Custom page size: " + customPage.getSize());
            System.out.println("Service - Custom page num: " + customPage.getCurrent());
            IPage<ARGCountryEntropy> page = this.argCountryEntropyMapper.selectPage(customPage, wrapper);
            System.out.println("Service - Actual result size: " + page.getRecords().size());
            return new PageUtils(page);
        } else {
            System.out.println("Service - Using standard page handling");
            //分页查询
            IPage<ARGCountryEntropy> page = this.page(
                    pageParam,
                    wrapper
            );
            System.out.println("Service - Actual result size: " + page.getRecords().size());
            return new PageUtils(page);
        }
    }
}