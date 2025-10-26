package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShangmendizhiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShangmendizhiView;


/**
 * 上门地址
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface ShangmendizhiService extends IService<ShangmendizhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShangmendizhiView> selectListView(Wrapper<ShangmendizhiEntity> wrapper);
   	
   	ShangmendizhiView selectView(@Param("ew") Wrapper<ShangmendizhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShangmendizhiEntity> wrapper);
   	

}

