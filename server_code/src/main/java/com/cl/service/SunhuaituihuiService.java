package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SunhuaituihuiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SunhuaituihuiView;


/**
 * 损坏退回
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface SunhuaituihuiService extends IService<SunhuaituihuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SunhuaituihuiView> selectListView(Wrapper<SunhuaituihuiEntity> wrapper);
   	
   	SunhuaituihuiView selectView(@Param("ew") Wrapper<SunhuaituihuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SunhuaituihuiEntity> wrapper);
   	

}

