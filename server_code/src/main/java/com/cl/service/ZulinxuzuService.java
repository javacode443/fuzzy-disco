package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZulinxuzuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZulinxuzuView;


/**
 * 租赁续租
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface ZulinxuzuService extends IService<ZulinxuzuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZulinxuzuView> selectListView(Wrapper<ZulinxuzuEntity> wrapper);
   	
   	ZulinxuzuView selectView(@Param("ew") Wrapper<ZulinxuzuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZulinxuzuEntity> wrapper);
   	

}

