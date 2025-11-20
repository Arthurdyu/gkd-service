package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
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

        // 确保分页参数存在
        if (!params.containsKey("curPage") || params.get("curPage") == null) {
            params.put("curPage", "1");
        }
        if (!params.containsKey("limit") || params.get("limit") == null) {
            params.put("limit", "10");
        }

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

        //分页查询
        IPage<ARGCountryEntropy> page = this.page(
                new Query<ARGCountryEntropy>().getPage(params),
                wrapper
        );
        return new PageUtils(page);
    }
}