package io.renren.modules.sys.service;

import io.renren.common.utils.PageUtils;
import io.renren.modules.sys.entity.SalmonellaMeta;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
* @author yearn
* @description 针对表【salmonella_meta】的数据库操作Service
* @createDate 2025-08-21 19:28:00
*/
public interface SalmonellaMetaService extends IService<SalmonellaMeta> {

    PageUtils queryPage(Map<String, Object> params);

    String getArgList(String strain);

    String getPlasmidList(String strain);

    Map<String, Object> getCountryStatistics(Map<String, Object> params);

    Map<String, Object> getYearStatistics(String year);
    Map<String, Object> getSerovarStatistics(String serovar);

    Map<String, Object> getSerovarSTCorrespondenceData(String serovar, String st, Integer number);

    Map<String, Object> getSTStatistics(String st);
    
    /**
     * 获取宿主统计信息
     * @param host 宿主参数（可选）
     * @return 宿主统计信息
     */
    Map<String, Object> getHostStatistics(String host);
}