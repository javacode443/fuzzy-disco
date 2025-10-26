package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussqicaizulinEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussqicaizulinView;


/**
 * 器材租赁评论表
 *
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface DiscussqicaizulinService extends IService<DiscussqicaizulinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussqicaizulinView> selectListView(Wrapper<DiscussqicaizulinEntity> wrapper);
   	
   	DiscussqicaizulinView selectView(@Param("ew") Wrapper<DiscussqicaizulinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussqicaizulinEntity> wrapper);
   	

}

