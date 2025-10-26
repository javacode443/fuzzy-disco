package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.QicaihuishouEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QicaihuishouView;


/**
 * 器材回收
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface QicaihuishouService extends IService<QicaihuishouEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QicaihuishouView> selectListView(Wrapper<QicaihuishouEntity> wrapper);
   	
   	QicaihuishouView selectView(@Param("ew") Wrapper<QicaihuishouEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QicaihuishouEntity> wrapper);
   	

}

