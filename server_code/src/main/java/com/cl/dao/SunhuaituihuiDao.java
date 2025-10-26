package com.cl.dao;

import com.cl.entity.SunhuaituihuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SunhuaituihuiView;


/**
 * 损坏退回
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface SunhuaituihuiDao extends BaseMapper<SunhuaituihuiEntity> {
	
	List<SunhuaituihuiView> selectListView(@Param("ew") Wrapper<SunhuaituihuiEntity> wrapper);

	List<SunhuaituihuiView> selectListView(Pagination page,@Param("ew") Wrapper<SunhuaituihuiEntity> wrapper);
	
	SunhuaituihuiView selectView(@Param("ew") Wrapper<SunhuaituihuiEntity> wrapper);
	

}
