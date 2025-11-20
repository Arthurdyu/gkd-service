package io.renren.modules.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.ARGSerovarEntropy;
import java.util.Map;

public interface ARGSerovarEntropyService extends IService<ARGSerovarEntropy> {

    PageUtils queryPage(Map<String, Object> params);
}
