package io.renren.modules.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.ARGHostEntropy;

import java.util.Map;

public interface ARGHostEntropyService extends IService<ARGHostEntropy> {

    PageUtils queryPage(Map<String, Object> params);
}
