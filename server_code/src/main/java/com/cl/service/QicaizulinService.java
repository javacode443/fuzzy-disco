package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.QicaizulinEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QicaizulinView;


/**
 * 器材租赁
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface QicaizulinService extends IService<QicaizulinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QicaizulinView> selectListView(Wrapper<QicaizulinEntity> wrapper);
   	
   	QicaizulinView selectView(@Param("ew") Wrapper<QicaizulinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QicaizulinEntity> wrapper);
   	

}

