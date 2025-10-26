package com.cl.dao;

import com.cl.entity.SheyingzuopinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SheyingzuopinView;


/**
 * 摄影作品
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:40
 */
public interface SheyingzuopinDao extends BaseMapper<SheyingzuopinEntity> {
	
	List<SheyingzuopinView> selectListView(@Param("ew") Wrapper<SheyingzuopinEntity> wrapper);

	List<SheyingzuopinView> selectListView(Pagination page,@Param("ew") Wrapper<SheyingzuopinEntity> wrapper);
	
	SheyingzuopinView selectView(@Param("ew") Wrapper<SheyingzuopinEntity> wrapper);
	

}
