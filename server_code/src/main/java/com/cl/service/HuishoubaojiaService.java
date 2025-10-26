package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.HuishoubaojiaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.HuishoubaojiaView;


/**
 * 回收报价
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface HuishoubaojiaService extends IService<HuishoubaojiaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuishoubaojiaView> selectListView(Wrapper<HuishoubaojiaEntity> wrapper);
   	
   	HuishoubaojiaView selectView(@Param("ew") Wrapper<HuishoubaojiaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuishoubaojiaEntity> wrapper);
   	

}

