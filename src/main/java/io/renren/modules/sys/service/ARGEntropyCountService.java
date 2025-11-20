package io.renren.modules.sys.service;

import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.ARGEntropyCount;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
* @author
* @description 针对表【arg_entropy_count】的数据库操作Service,import 实体类 ARGEntropyCount
* @createDate 2025-11-03
*/
public interface ARGEntropyCountService extends IService<ARGEntropyCount> {

    PageUtils queryPage(Map<String, Object> params);

}
