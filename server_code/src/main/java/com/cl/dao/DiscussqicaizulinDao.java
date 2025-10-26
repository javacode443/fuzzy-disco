package com.cl.dao;

import com.cl.entity.DiscussqicaizulinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussqicaizulinView;


/**
 * 器材租赁评论表
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface DiscussqicaizulinDao extends BaseMapper<DiscussqicaizulinEntity> {
	
	List<DiscussqicaizulinView> selectListView(@Param("ew") Wrapper<DiscussqicaizulinEntity> wrapper);

	List<DiscussqicaizulinView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussqicaizulinEntity> wrapper);
	
	DiscussqicaizulinView selectView(@Param("ew") Wrapper<DiscussqicaizulinEntity> wrapper);
	

}
