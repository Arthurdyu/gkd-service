package io.renren.modules.sys.controller.sunburst;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.renren.common.utils.R;
import io.renren.modules.sys.entity.SalmonellaMetaInvasive;
import io.renren.modules.sys.service.SalmonellaMetaInvasiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


@RestController
@RequestMapping("/home/sunburst")
public class SunburstController {

    @Autowired
    private SalmonellaMetaInvasiveService salmonellaMetaInvasiveService;

    @GetMapping("/getSunburst")
    public R getSunburst(
            @RequestParam(required = false) String id,
            @RequestParam(required = false) Integer human,
            @RequestParam(required = false) Integer animal,
            @RequestParam(required = false) Integer environment,
            @RequestParam(required = false) Integer humanClinical,
            @RequestParam(required = false) Integer humanNonClincal,
            @RequestParam(required = false) Integer animalDomesticAnimal,
            @RequestParam(required = false) Integer animalWildAnimal,
            @RequestParam(required = false) Integer envAnimalAssociated,
            @RequestParam(required = false) Integer envPlantAssociated,
            @RequestParam(required = false) Integer envWater,
            @RequestParam(required = false) Integer envSoil,
            @RequestParam(required = false) Integer food,
            @RequestParam(required = false) Integer foodPlantOrigin,
            @RequestParam(required = false) Integer foodAnimalOrigin,
            @RequestParam(required = false) Integer foodFeedPlantOrigin,
            @RequestParam(required = false) Integer foodFeedAnimalOrigin) {


        Map<String, Object> data = new HashMap<>();


        populateSunburstDataFromDBWithAggregation(data, id);


        // Human子分类目前需单独计算
        QueryWrapper<SalmonellaMetaInvasive> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("`One Health`", "human")
                .isNotNull("`Disease(Clinics/Age)`");
        int humanClinicalCount = salmonellaMetaInvasiveService.count(queryWrapper);
        data.put("Human_Clinical", humanClinicalCount);
        int humanCount = (int) data.get("Human");
        int humanNonClinicalCount = humanCount - humanClinicalCount;
        data.put("Human_Non_Clincal", humanNonClinicalCount);

        return R.ok().put("data", data);
    }

    private void populateSunburstDataFromDBWithAggregation(Map<String, Object> data, String id) {
        // 统计顶层分类数据 (One Health)
        countByField("One Health", "Human", "human", data);
        countByField("One Health", "Animal", "animal", data);
        countByField("One Health", "Environment", "environment", data);
        countByField("One Health", "Food", "food", data);

        //统计子分类数据 (One Health2)
        //countByField("Disease(Clinics/Age)", "Human_Clinical", "human_clinical", data);
        countByField("One Health_2", "Animal_Domestic_Animal", "Domestic_Animal", data);
        countByField("One Health_2", "Animal_Wild_Animal", "Wild_Animal", data);
        countByField("One Health_2", "Env_Plant_Associated", "Plant_Associated", data);
        countByField("One Health_2", "Env_Animal_Associated", "Animal_Associated", data);
        countByField("One Health_2", "Env_Water", "Water", data);
        countByField("One Health_2", "Env_Soil", "Soil", data);
        countByField("One Health_2", "Food_Plant_Origin", "Plant_Origin", data);
        countByField("One Health_2", "Food_Animal_Origin", "Animal_Origin", data);
        countByField("One Health_2", "Food_feed_Plant_Origin", "Feed_Plant_Origin", data);
        countByField("One Health_2", "Food_feed_Animal_Origin", "Feed_Animal_Origin", data);

    }

    private void countByField(String fieldName, String resultKey, String fieldValue, Map<String, Object> data) {
        QueryWrapper<SalmonellaMetaInvasive> queryWrapper = new QueryWrapper<>();
        queryWrapper.apply("`" + fieldName + "` = {0}", fieldValue);
        int count = salmonellaMetaInvasiveService.count(queryWrapper);
        data.put(resultKey, count);
    }
}

