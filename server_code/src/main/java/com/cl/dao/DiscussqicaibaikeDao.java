package com.cl.dao;

import com.cl.entity.DiscussqicaibaikeEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussqicaibaikeView;


/**
 * 器材百科评论表
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface DiscussqicaibaikeDao extends BaseMapper<DiscussqicaibaikeEntity> {
	
	List<DiscussqicaibaikeView> selectListView(@Param("ew") Wrapper<DiscussqicaibaikeEntity> wrapper);

	List<DiscussqicaibaikeView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussqicaibaikeEntity> wrapper);
	
	DiscussqicaibaikeView selectView(@Param("ew") Wrapper<DiscussqicaibaikeEntity> wrapper);
	

}
