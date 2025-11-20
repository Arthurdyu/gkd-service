package io.renren.modules.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.ARGCountryEntropy; //引入实体类

import java.util.Map;

/**
* @author
* @description 针对表【arg_country_combination】的数据库操作Service
* @createDate 2025-11-03
*/


public interface ARGCountryEntropyService extends IService<ARGCountryEntropy> {

    PageUtils queryPage(Map<String, Object> params);

}
