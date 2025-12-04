package io.renren.modules.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.renren.common.utils.PageUtils;
import io.renren.common.utils.Query;
import io.renren.modules.sys.entity.SalmonellaMeta;
import io.renren.modules.sys.service.SalmonellaMetaService;
import io.renren.modules.sys.mapper.SalmonellaMetaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
* @author yearn
* @description 针对表【salmonella_meta】的数据库操作Service实现
* @createDate 2025-08-21 19:28:00
*/
@Service
public class SalmonellaMetaServiceImpl extends ServiceImpl<SalmonellaMetaMapper, SalmonellaMeta>
    implements SalmonellaMetaService{

    @Autowired
    private SalmonellaMetaMapper salmonellaMetaMapper;

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        // 获取查询参数
        String strain = (String) params.get("strain");
        String subspecies = (String) params.get("subspecies");
        String serovar = (String) params.get("serovar");
        String st = (String) params.get("st");
        String isolationSource = (String) params.get("isolationSource");
        String host = (String) params.get("host");
        String collectionYear = (String) params.get("collectionYear");
        String country = (String) params.get("country");
        String oneHealth = (String) params.get("oneHealth");
        String oneHealth2 = (String) params.get("oneHealth2");
        String oneHealth3 = (String) params.get("oneHealth3");
        String argList = (String) params.get("argList");
        String plasmidList = (String) params.get("plasmidList");
        Integer argNumber = (Integer) params.get("argNumber");
        Integer vfNumber = (Integer) params.get("vfNumber");
        String invasive = (String) params.get("invasive");

        // 构建查询条件
        QueryWrapper<SalmonellaMeta> wrapper = new QueryWrapper<>();

        // 收集需要返回的字段
        Set<String> selectFields = new HashSet<>();
        selectFields.add("strain"); // 至少包含主键或基本字段

        // 字符串类型的模糊查询
        if (StringUtils.isNotBlank(strain)) {
            wrapper.like("strain", strain);
        }
        selectFields.add("strain");

        if (StringUtils.isNotBlank(subspecies)) {
            wrapper.eq("subspecies_1", subspecies);
        }
        selectFields.add("subspecies_1");

        if (StringUtils.isNotBlank(serovar)) {
            wrapper.eq("serovar", serovar);
        }
        selectFields.add("serovar");

        if (StringUtils.isNotBlank(st)) {
            wrapper.eq("st", st);
        }
        selectFields.add("st");

        if (StringUtils.isNotBlank(isolationSource)) {
            wrapper.eq("isolation_source", isolationSource);
        }
        selectFields.add("isolation_source");

        if (StringUtils.isNotBlank(host)) {
            wrapper.eq("host", host);
        }
        selectFields.add("host");


        if (StringUtils.isNotBlank(collectionYear)) {
            wrapper.eq("collection_year", collectionYear);
        }
        selectFields.add("collection_year");

        if (StringUtils.isNotBlank(country)) {
            wrapper.eq("country", country);
        }
        selectFields.add("country");

        if (StringUtils.isNotBlank(oneHealth)) {
            wrapper.eq("one_health", oneHealth);
        }
        selectFields.add("one_health");

        if (StringUtils.isNotBlank(oneHealth2)) {
            wrapper.eq("one_health_secondary", oneHealth2);
        }
        selectFields.add("one_health_secondary");

        if (StringUtils.isNotBlank(oneHealth3)) {
            wrapper.eq("one_health_tertiary", oneHealth3);
        }
        selectFields.add("one_health_tertiary");

        if (StringUtils.isNotBlank(invasive)) {
            wrapper.eq("invasive_index", invasive);
        }
        selectFields.add("invasive_index");

        // 数值类型的精确查询
        if (argNumber != null) {
            wrapper.eq("arg_number", argNumber);
        }
        selectFields.add("arg_number");

        // plasmidList列表模糊查询
        if (StringUtils.isNotBlank(plasmidList)) {
            wrapper.like("plasmid_list", plasmidList);
        }
        selectFields.add("plasmid_list");

        if (vfNumber != null) {
            wrapper.eq("vf_number", vfNumber);
        }
        selectFields.add("vf_number");

        // ARG列表模糊查询
        if (StringUtils.isNotBlank(argList)) {
            wrapper.like("arg_list", argList);
        }
        selectFields.add("arg_list");

        // 指定要返回的字段
        if (!selectFields.isEmpty()) {
            wrapper.select(selectFields.toArray(new String[0]));
        }

        //分页查询
        // 获取排序参数
        String sidx = (String) params.get("sidx");
        String order = (String) params.get("order");
        
        // 创建分页对象
        IPage<SalmonellaMeta> page;
        if (StringUtils.isNotBlank(sidx)) {
            // 如果提供了排序字段，则应用排序
            // 需要将Java字段名转换为数据库字段名
            String dbColumn = convertJavaFieldToDbColumn(sidx);
            boolean isAsc = "asc".equalsIgnoreCase(order);
            page = this.page(
                    new Query<SalmonellaMeta>().getPage(params, dbColumn, isAsc),
                    wrapper
            );
        } else {
            // 如果没有提供排序字段，则使用默认分页
            page = this.page(
                    new Query<SalmonellaMeta>().getPage(params),
                    wrapper
            );
        }
        return new PageUtils(page);
    }

    @Override
    public String getArgList(String strain) {
        return salmonellaMetaMapper.getArgList(strain);
    }

    @Override
    public String getPlasmidList(String strain) {
        return salmonellaMetaMapper.getPlasmidList(strain);
    }

    @Override
    public Map<String, Object> getCountryStatistics(Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();

        // 获取查询参数
        Object countryObj = params.get("country");
        Object serovarObj = params.get("serovar");
        Object stObj = params.get("st");
        Object hostObj = params.get("host");
        Object onehealthObj = params.get("oneHealth");
        String yearStart = (String) params.get("yearStart");
        String yearEnd = (String) params.get("yearEnd");

        // 构建查询条件
        QueryWrapper<SalmonellaMeta> wrapper = new QueryWrapper<>();

        // 添加筛选条件 - 处理数组参数
        if (countryObj != null) {
            if (countryObj instanceof String[]) {
                String[] countries = (String[]) countryObj;
                if (countries.length > 0) {
                    wrapper.in("country", (Object[]) countries);
                }
            } else if (countryObj instanceof String) {
                wrapper.eq("country", (String) countryObj);
            }
        }

        if (serovarObj != null) {
            if (serovarObj instanceof String[]) {
                String[] serovars = (String[]) serovarObj;
                if (serovars.length > 0) {
                    wrapper.in("serovar", (Object[]) serovars);
                }
            } else if (serovarObj instanceof String) {
                wrapper.eq("serovar", (String) serovarObj);
            }
        }

        //ST需要进行模糊匹配
        if (stObj != null) {
            if (stObj instanceof String[]) {
                String[] sts = (String[]) stObj;
                if (sts.length > 0) {
                    // 处理ST数组参数
                    Object[] processedSts = new Object[sts.length];
                    for (int i = 0; i < sts.length; i++) {
                        if (sts[i].startsWith("ST")) {
                            processedSts[i] = sts[i];
                        } else {
                            processedSts[i] = "ST" + sts[i];
                        }
                    }
                    wrapper.in("st", processedSts);
                }
            } else if (stObj instanceof String) {
                String st = (String) stObj;
                if (st.startsWith("ST")) {
                    // 如果参数已经包含 "ST" 前缀，直接使用
                    wrapper.eq("st", st);
                } else {
                    // 否则添加 "ST" 前缀
                    wrapper.eq("st", "ST" + st);
                }
            }
        }

        if (hostObj != null) {
            if (hostObj instanceof String[]) {
                String[] hosts = (String[]) hostObj;
                if (hosts.length > 0) {
                    wrapper.in("host", (Object[]) hosts);
                }
            } else if (hostObj instanceof String) {
                wrapper.eq("host", (String) hostObj);
            }
        }

        if (onehealthObj != null) {
            if (onehealthObj instanceof String[]) {
                String[] onehealths = (String[]) onehealthObj;
                if (onehealths.length > 0) {
                    wrapper.in("one_health", (Object[]) onehealths);
                }
            } else if (onehealthObj instanceof String) {
                wrapper.eq("one_health", (String) onehealthObj);
            }
        }

        // 年份范围查询
        if (StringUtils.isNotBlank(yearStart) && StringUtils.isNotBlank(yearEnd)) {
            try {
                int startYear = Integer.parseInt(yearStart);
                int endYear = Integer.parseInt(yearEnd);
                wrapper.between("collection_year", startYear, endYear);
            } catch (NumberFormatException e) {
                // 年份格式错误，忽略
            }
        } else if (StringUtils.isNotBlank(yearStart)) {
            try {
                int startYear = Integer.parseInt(yearStart);
                wrapper.ge("collection_year", startYear);
            } catch (NumberFormatException e) {
                // 忽略
            }
        } else if (StringUtils.isNotBlank(yearEnd)) {
            try {
                int endYear = Integer.parseInt(yearEnd);
                wrapper.le("collection_year", endYear);
            } catch (NumberFormatException e) {
                // 忽略
            }
        }

        // 如果指定了国家，只返回该国家的数量
        if (countryObj != null && 
            ((countryObj instanceof String && StringUtils.isNotBlank((String) countryObj)) ||
             (countryObj instanceof String[] && ((String[]) countryObj).length > 0))) {
            Integer count = this.salmonellaMetaMapper.selectCount(wrapper);

            result.put("total", 1);

            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> item = new HashMap<>();
            
            // 根据不同类型的country参数设置返回值
            if (countryObj instanceof String[]) {
                item.put("country", String.join(",", (String[]) countryObj));
            } else {
                item.put("country", countryObj);
            }
            item.put("number", count);
            list.add(item);

            result.put("list", list);
        }
        // 如果未指定国家，按国家分组统计
        else {
            // 确保 country 不为 null 或空
            wrapper.isNotNull("country").ne("country", "");

            // 使用数据库聚合查询
            List<Map<String, Object>> countryStats = salmonellaMetaMapper.getCountryStatisticsWithConditions(wrapper);

            int total = countryStats.size();
            result.put("total", total);

            // 转换为前端需要的格式：{ country: "China", number: 100 }
            List<Map<String, Object>> list = new ArrayList<>();
            for (Map<String, Object> stat : countryStats) {
                Map<String, Object> item = new HashMap<>();
                item.put("country", stat.get("country"));
                item.put("number", stat.get("count")); // 注意：数据库返回字段是 count
                list.add(item);
            }

            result.put("list", list);
        }

        return result;
    }




    @Override
    public Map<String, Object> getYearStatistics(String year) {
        Map<String, Object> result = new HashMap<>();

        if (year != null && !year.isEmpty()) {
            // 如果指定了年份，只返回该年份的数量
            QueryWrapper<SalmonellaMeta> wrapper = new QueryWrapper<>();
            wrapper.eq("collection_year", year);

            Integer count = this.count(wrapper);

            result.put("total", 1);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> item = new HashMap<>();
            item.put("year", year);
            item.put("number", count);
            list.add(item);
            result.put("list", list);
        } else {
            // 如果没有指定年份，返回所有年份的统计数据
            List<Map<String, Object>> yearStats = salmonellaMetaMapper.getYearStatistics();

            // 计算总数
            int total = yearStats.size();
            result.put("total", total);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();
            for (Map<String, Object> stat : yearStats) {
                Map<String, Object> item = new HashMap<>();
                item.put("year", stat.get("collection_year"));
                item.put("number", stat.get("count"));
                list.add(item);
            }
            result.put("list", list);
        }
        return result;
    }

    @Override
    public Map<String, Object> getSerovarStatistics(String serovar) {
        Map<String, Object> result = new HashMap<>();
        if (serovar != null && !serovar.isEmpty()) {
            // 如果指定了serovar，只返回该serovar的数量
            QueryWrapper<SalmonellaMeta> wrapper = new QueryWrapper<>();
            wrapper.eq("serovar", serovar);

            Integer count = this.count(wrapper);

            result.put("total", 1);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> item = new HashMap<>();
            item.put("serovar", serovar);
            item.put("number", count);
            list.add(item);
            result.put("list", list);
        } else {
            // 如果没有指血清型，返回所有血清型的统计数据
            List<Map<String, Object>> allSerovarStats = salmonellaMetaMapper.getSerovarStatistics();

            // 计算总数
            int total = allSerovarStats.size();
            result.put("total", total);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();

            // 取前10个血清型
            int topCount = Math.min(10, allSerovarStats.size());
            for (int i = 0; i < topCount; i++) {
                Map<String, Object> stat = allSerovarStats.get(i);
                Map<String, Object> item = new HashMap<>();
                item.put("serovar", stat.get("name"));
                item.put("number", stat.get("value"));
                list.add(item);
            }

            // 计算并添加OtherSerovars
            if (allSerovarStats.size() > 10) {
                long otherCount = 0;
                for (int i = 10; i < allSerovarStats.size(); i++) {
                    Map<String, Object> stat = allSerovarStats.get(i);
                    otherCount += ((Number) stat.get("value")).longValue();
                }
                Map<String, Object> otherItem = new HashMap<>();
                otherItem.put("serovar", "OtherSerovars");
                otherItem.put("number", otherCount);
                list.add(otherItem);
            }

            result.put("list", list);
            return result;
        }
        return result;
    }

    @Override
    public Map<String, Object> getSerovarSTCorrespondenceData(String serovar, String st, Integer number) {
        // 查询数据库获取血清型和ST型的对应关系数据
        List<Map<String, Object>> dataList = this.baseMapper.getSerovarSTCorrespondenceData(serovar, st, number);

        // 构造返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("list", dataList);

        return result;
    }

    @Override
    public Map<String, Object> getSTStatistics(String st) {
        Map<String, Object> result = new HashMap<>();
        if (st != null && !st.isEmpty()) {
            // 如果指定了st，只返回该st的数量
            QueryWrapper<SalmonellaMeta> wrapper = new QueryWrapper<>();
            wrapper.eq("st", st);

            Integer count = this.count(wrapper);

            result.put("total", 1);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> item = new HashMap<>();
            item.put("st", st);
            item.put("number", count);
            list.add(item);
            result.put("list", list);
        } else {
            // 如果没有指血清型，返回所有血清型的统计数据
            List<Map<String, Object>> allSTStats = salmonellaMetaMapper.getSTStatistics();

            // 计算总数
            int total = allSTStats.size();
            result.put("total", total);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();

            // 取前10个ST型
            int topCount = Math.min(10, allSTStats.size());
            for (int i = 0; i < topCount; i++) {
                Map<String, Object> stat = allSTStats.get(i);
                Map<String, Object> item = new HashMap<>();
                item.put("st", stat.get("name"));
                item.put("number", stat.get("value"));
                list.add(item);
            }

            // 计算并添加OtherSTs
            if (allSTStats.size() > 10) {
                long otherCount = 0;
                for (int i = 10; i < allSTStats.size(); i++) {
                    Map<String, Object> stat = allSTStats.get(i);
                    otherCount += ((Number) stat.get("value")).longValue();
                }
                Map<String, Object> otherItem = new HashMap<>();
                otherItem.put("st", "OtherSTs");
                otherItem.put("number", otherCount);
                list.add(otherItem);
            }

            result.put("list", list);
        }
        return result;
    }

    @Override
    public Map<String, Object> getHostStatistics(String host) {
        Map<String, Object> result = new HashMap<>();
        if (host != null && !host.isEmpty()) {
            // 如果指定了host，只返回该host的数量
            QueryWrapper<SalmonellaMeta> wrapper = new QueryWrapper<>();
            wrapper.eq("host", host);

            Integer count = this.count(wrapper);

            result.put("total", 1);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> item = new HashMap<>();
            item.put("host", host);
            item.put("number", count);
            list.add(item);
            result.put("list", list);
        } else {
            // 如果没有指定宿主，返回所有宿主的统计数据
            List<Map<String, Object>> allHostStats = salmonellaMetaMapper.getHostStatistics();

            // 计算总数
            int total = allHostStats.size();
            result.put("total", total);

            // 构建列表数据
            List<Map<String, Object>> list = new ArrayList<>();

            // 取前200个宿主
            int topCount = Math.min(200, allHostStats.size());
            for (int i = 0; i < topCount; i++) {
                Map<String, Object> stat = allHostStats.get(i);
                Map<String, Object> item = new HashMap<>();
                item.put("host", stat.get("name"));
                item.put("number", stat.get("value"));
                list.add(item);
            }

            // 计算并添加OtherHosts
            if (allHostStats.size() > 200) {
                long otherCount = 0;
                for (int i = 10; i < allHostStats.size(); i++) {
                    Map<String, Object> stat = allHostStats.get(i);
                    otherCount += ((Number) stat.get("value")).longValue();
                }
                Map<String, Object> otherItem = new HashMap<>();
                otherItem.put("host", "OtherHosts");
                otherItem.put("number", otherCount);
                list.add(otherItem);
            }

            result.put("list", list);
        }
        return result;
    }

    /**
     * 将Java字段名转换为数据库字段名
     * @param javaField Java字段名
     * @return 数据库字段名
     */
    private String convertJavaFieldToDbColumn(String javaField) {
        switch (javaField) {
            case "strain":
                return "strain";
            case "collectionYear":
                return "collection_year";
            case "country":
                return "country";
            case "isolationSource":
                return "isolation_source";
            case "host":
                return "host";
            case "oneHealth":
                return "one_health";
            case "oneHealth2":
                return "one_health_secondary";
            case "oneHealth3":
                return "one_health_tertiary";
            case "sourceOfAnimalHuman":
                return "source_of_animal_human";
            case "originalCopy":
                return "original_copy";
            case "diseaseDetail":
                return "disease_detail";
            case "hostSpeciesClassfication":
                return "host_species_classfication";
            case "serovar":
                return "serovar";
            case "subspecies1":
                return "subspecies_1";
            case "subspecies2":
                return "subspecies_2";
            case "st":
                return "st";
            case "argNumber":
                return "arg_number";
            case "argList":
                return "arg_list";
            case "tetracycline":
                return "tetracycline";
            case "aminoglycoside":
                return "aminoglycoside";
            case "betalactam":
                return "betalactam";
            case "amphenicol":
                return "amphenicol";
            case "quinolone":
                return "quinolone";
            case "sulphonamide":
                return "sulphonamide";
            case "trimethoprim":
                return "trimethoprim";
            case "macrolide":
                return "macrolide";
            case "fosfomycin":
                return "fosfomycin";
            case "lincosamide":
                return "lincosamide";
            case "polymyxin":
                return "polymyxin";
            case "glycopeptide":
                return "glycopeptide";
            case "carbapenemY":
                return "carbapenem_y";
            case "thirdGenerationEphalosporins":
                return "third_generation_ephalosporins";
            case "fiveKeyArgs":
                return "five_key_args";
            case "pasmidNumber":
                return "pasmid_number";
            case "plasmidList":
                return "plasmid_list";
            case "invasiveIndex":
                return "invasive_index";
            case "vfNumber":
                return "vf_number";
            default:
                return javaField; // 如果找不到匹配项，返回原字段名
        }
    }
}