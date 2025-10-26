package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZulincheEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZulincheView;


/**
 * 租赁车
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface ZulincheService extends IService<ZulincheEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZulincheView> selectListView(Wrapper<ZulincheEntity> wrapper);
   	
   	ZulincheView selectView(@Param("ew") Wrapper<ZulincheEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZulincheEntity> wrapper);
   	

}

