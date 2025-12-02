package io.renren.modules.sys.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import io.renren.modules.sys.entity.SalmonellaMeta;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

/**
* @author yearn
* @description 针对表【salmonella_meta】的数据库操作Mapper
* @createDate 2025-08-21 19:28:00
* @Entity io.renren.modules.sys.entity.SalmonellaMeta
*/
@Mapper
public interface SalmonellaMetaMapper extends BaseMapper<SalmonellaMeta> {

    @Update("UPDATE salmonella_meta SET arg_list = (SELECT args FROM salmonella_args_colums WHERE strain = salmonella_meta.strain)")
    int updateArgList();

    @Select("SELECT args FROM salmonella_args_colums WHERE strain = #{strain}")
    String getArgList(String strain);

    @Select("SELECT plasmid_list FROM salmonella_meta WHERE strain = #{strain}")
    String getPlasmidList(String strain);

    /*
    * 统计国家及其数量
    * */
    @Select("SELECT country, COUNT(*) as count FROM salmonella_meta WHERE country IS NOT NULL AND country != '' GROUP BY country ORDER BY count DESC")
    List<Map<String, Object>> getCountryStatistics();

    /*
    * 统计年份及其数量
    * */

    @Select("SELECT collection_year, COUNT(*) as count FROM salmonella_meta WHERE collection_year IS NOT NULL AND collection_year != '' GROUP BY collection_year ORDER BY collection_year ASC")
    List<Map<String, Object>> getYearStatistics();


    /*
    * 统计serovar及其数量
    * */
    @Select("SELECT serovar as name, COUNT(*) as value FROM salmonella_meta WHERE serovar IS NOT NULL AND serovar != '' GROUP BY serovar ORDER BY COUNT(*) DESC")
    List<Map<String, Object>> getSerovarStatistics();


    List<Map<String, Object>> getSerovarSTCorrespondenceData(String serovar, String st, Integer number);

    @Select("SELECT st as name, COUNT(*) as value FROM salmonella_meta WHERE st IS NOT NULL AND st != '' GROUP BY st ORDER BY COUNT(*) DESC")
    List<Map<String, Object>> getSTStatistics();

    @Select("SELECT country, COUNT(*) AS count " +
            "FROM salmonella_meta " +
            "${ew.customSqlSegment} " +
            "GROUP BY country " +
            "HAVING country IS NOT NULL AND country != '' " +
            "ORDER BY count DESC")
    List<Map<String, Object>> getCountryStatisticsWithConditions(
            @Param("ew") QueryWrapper<SalmonellaMeta> wrapper
    );
    
    /*
    * 统计宿主及其数量
    * */
    @Select("SELECT host as name, COUNT(*) as value FROM salmonella_meta WHERE host IS NOT NULL AND host != '' GROUP BY host ORDER BY COUNT(*) DESC")
    List<Map<String, Object>> getHostStatistics();
}