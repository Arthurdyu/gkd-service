package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.ARGHostEntropy;
import io.renren.modules.sys.mapper.ARGHostEntropyMapper;
import io.renren.modules.sys.service.ARGHostEntropyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ARGHostEntropyServiceimpl extends ServiceImpl<ARGHostEntropyMapper, ARGHostEntropy>
        implements ARGHostEntropyService {

        @Autowired
        private ARGHostEntropyMapper argHostEntropyMapper;

        @Override
        public PageUtils queryPage(Map<String, Object> params) {
            //获取查询参数
            String arg = (String) params.get("arg");
            String host = (String) params.get("host");
            Integer genomeNumberOfHostCarryingTheARG = (Integer) params.get("genomeNumberOfHostCarryingTheARG");
            Integer totalGenomeNumberOfTheHost = (Integer) params.get("totalGenomeNumberOfTheHost");
            Double percent = (Double) params.get("percent");
            Double hostEntropy = (Double) params.get("hostEntropy");

            //构建查询条件
            QueryWrapper<ARGHostEntropy> wrapper = new QueryWrapper<>();
            // 字符串类型的模糊查询, columnnName 是数据库字段名，要保持一致,但大小写不敏感
            if (StringUtils.isNotBlank(arg)){
                wrapper.like("arg", arg);

            }
            if (StringUtils.isNotBlank(host)){
                wrapper.like("host", host);

            }
            if (genomeNumberOfHostCarryingTheARG != null){
                wrapper.eq("Genome_number_of_host_carrying_the_ARG", genomeNumberOfHostCarryingTheARG);

            }
            if (totalGenomeNumberOfTheHost != null){
                wrapper.eq("Total_genome_number_of_the_host", totalGenomeNumberOfTheHost);

            }
            if (percent != null){
                wrapper.eq("percent", percent);

            }
            if (hostEntropy != null){
                wrapper.eq("Niche_Entropy", hostEntropy);

            }

            // 获取分页参数
            IPage<ARGHostEntropy> pageParam = new Query<ARGHostEntropy>().getPage(params);
            
            // 对于大数据量导出场景，直接使用自定义分页查询
            if (pageParam.getSize() > 1000) {
                // 创建新的分页对象，避免MyBatis Plus插件的限制
                Page<ARGHostEntropy> customPage = new Page<>(pageParam.getCurrent(), pageParam.getSize(), false);
                IPage<ARGHostEntropy> page = this.argHostEntropyMapper.selectPage(customPage, wrapper);
                return new PageUtils(page);
            } else {
                //分页查询
                IPage<ARGHostEntropy> page = this.page(
                        pageParam,wrapper
                );
                return new PageUtils(page);
            }
        }

}