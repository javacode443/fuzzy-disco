package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussqicaibaikeEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussqicaibaikeView;


/**
 * 器材百科评论表
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface DiscussqicaibaikeService extends IService<DiscussqicaibaikeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussqicaibaikeView> selectListView(Wrapper<DiscussqicaibaikeEntity> wrapper);
   	
   	DiscussqicaibaikeView selectView(@Param("ew") Wrapper<DiscussqicaibaikeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussqicaibaikeEntity> wrapper);
   	

}

