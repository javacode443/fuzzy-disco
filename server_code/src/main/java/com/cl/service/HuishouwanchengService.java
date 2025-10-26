package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.HuishouwanchengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.HuishouwanchengView;


/**
 * 回收完成
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface HuishouwanchengService extends IService<HuishouwanchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuishouwanchengView> selectListView(Wrapper<HuishouwanchengEntity> wrapper);
   	
   	HuishouwanchengView selectView(@Param("ew") Wrapper<HuishouwanchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuishouwanchengEntity> wrapper);
   	

}

