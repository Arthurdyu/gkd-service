package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.ARGSerovarEntropy;
import io.renren.modules.sys.mapper.ARGSerovarEntropyMapper;
import io.renren.modules.sys.service.ARGSerovarEntropyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ARGSerovarEntropyServiceImpl extends ServiceImpl<ARGSerovarEntropyMapper, ARGSerovarEntropy>
        implements ARGSerovarEntropyService {

        @Autowired
        private ARGSerovarEntropyMapper argSerovarEntropyMapper;

        @Override
        public PageUtils queryPage(Map<String, Object> params) {
            //获取查询参数
            String arg = (String) params.get("arg");
            String serovar = (String) params.get("serovar");
            Integer genomeNumberOfSerovarCarryingTheARG = (Integer) params.get("genomeNumberOfSerovarCarryingTheARG");
            Integer totalGenomeNumberOfTheSerovar = (Integer) params.get("totalGenomeNumberOfTheSerovar");
            Double percent = (Double) params.get("percent");
            Double serovarEntropy = (Double) params.get("serovarEntropy");

            //构建查询条件
            QueryWrapper<ARGSerovarEntropy> wrapper = new QueryWrapper<>();

            // 字符串类型的模糊查询, columnnName 是数据库字段名，要保持一致,但大小写不敏感
            if (StringUtils.isNotBlank(arg)) {
                wrapper.like("arg", arg);
            }
            if (StringUtils.isNotBlank(serovar)) {
                wrapper.like("serovar", serovar);
            }
            if (genomeNumberOfSerovarCarryingTheARG != null){
                wrapper.eq("Genome_number_of_serovar_carrying_the_ARG", genomeNumberOfSerovarCarryingTheARG);
            }
            if (totalGenomeNumberOfTheSerovar != null){
                wrapper.eq("Total_genome_number_of_the_serovar", totalGenomeNumberOfTheSerovar);
            }
            if (percent != null){
                wrapper.eq("percent", percent);
            }
            if (serovarEntropy != null){
                wrapper.eq("Serovar_Entropy", serovarEntropy);
            }

            // 获取分页参数
            IPage<ARGSerovarEntropy> pageParam = new Query<ARGSerovarEntropy>().getPage(params);
            
            // 对于大数据量导出场景，直接使用自定义分页查询
            if (pageParam.getSize() > 1000) {
                // 创建新的分页对象，避免MyBatis Plus插件的限制
                Page<ARGSerovarEntropy> customPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), false);
                IPage<ARGSerovarEntropy> page = this.argSerovarEntropyMapper.selectPage(customPage, wrapper);
                return new PageUtils(page);
            } else {
                //分页查询
                IPage<ARGSerovarEntropy> page = this.page(
                        pageParam,
                        wrapper
                );
                return new PageUtils(page);
            }
        }

}