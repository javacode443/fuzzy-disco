package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.QicaibaikeEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QicaibaikeView;


/**
 * 器材百科
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface QicaibaikeService extends IService<QicaibaikeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QicaibaikeView> selectListView(Wrapper<QicaibaikeEntity> wrapper);
   	
   	QicaibaikeView selectView(@Param("ew") Wrapper<QicaibaikeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QicaibaikeEntity> wrapper);
   	

}

