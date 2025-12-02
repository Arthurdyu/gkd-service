package io.renren.modules.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.renren.modules.sys.entity.SalmonellaArgsColums;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * @Author: xywang
 * @Description: Salmonella Args Columns
 * @Entity: SalmonellaArgsColums
 */

@Mapper
public interface SalmonellaArgsColumsMapper extends BaseMapper<SalmonellaArgsColums> {

    @Select("SELECT args FROM salmonella_args_colums WHERE strain = #{strain}")
    String getArgList(String strain);

}