package com.cl.dao;

import com.cl.entity.ShangmendizhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShangmendizhiView;


/**
 * 上门地址
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface ShangmendizhiDao extends BaseMapper<ShangmendizhiEntity> {
	
	List<ShangmendizhiView> selectListView(@Param("ew") Wrapper<ShangmendizhiEntity> wrapper);

	List<ShangmendizhiView> selectListView(Pagination page,@Param("ew") Wrapper<ShangmendizhiEntity> wrapper);
	
	ShangmendizhiView selectView(@Param("ew") Wrapper<ShangmendizhiEntity> wrapper);
	

}
