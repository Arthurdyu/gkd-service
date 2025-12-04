package io.renren.common.utils;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.renren.common.xss.SQLFilter;
import org.apache.commons.lang.StringUtils;

import java.util.Map;

/**
 * 查询参数
 *
 * @author Mark sunlightcs@gmail.com
 */
public class Query<T> {

    public IPage<T> getPage(Map<String, Object> params) {
        return this.getPage(params, null, false);
    }

    public IPage<T> getPage(Map<String, Object> params, String defaultOrderField, boolean isAsc) {
        //分页参数
        long curPage = 1;
        long limit = 10;

        // 优先使用Constant定义的参数名
        if(params.get(Constant.PAGE) != null){
            curPage = Long.parseLong((String)params.get(Constant.PAGE));
        } else if (params.get("curPage") != null) {
            curPage = Long.parseLong(params.get("curPage").toString());
        }
        
        if(params.get(Constant.LIMIT) != null){
            limit = Long.parseLong((String)params.get(Constant.LIMIT));
        } else if (params.get("limit") != null) {
            limit = Long.parseLong(params.get("limit").toString());
        }

        // 添加导出场景的大数据量支持
        // 如果 limit 超过常规分页限制，则允许更大的值（用于数据导出）
        if (limit > 1000) {
            // 设置一个合理的最大值，防止内存溢出
            limit = Math.min(limit, 1000000);
        }
        // 移除了对500-1000之间limit值的限制，允许这些值正常使用

        //分页对象
        Page<T> page = new Page<>(curPage, limit);

        //排序字段
        if (StringUtils.isNotBlank(defaultOrderField)) {
            defaultOrderField = SQLFilter.sqlInject(defaultOrderField);
            if (isAsc) {
                page.addOrder(OrderItem.asc(defaultOrderField));
            } else {
                page.addOrder(OrderItem.desc(defaultOrderField));
            }
        }

        return page;
    }
}