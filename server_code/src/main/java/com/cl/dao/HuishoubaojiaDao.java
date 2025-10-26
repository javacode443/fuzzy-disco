package com.cl.dao;

import com.cl.entity.HuishoubaojiaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.HuishoubaojiaView;


/**
 * 回收报价
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface HuishoubaojiaDao extends BaseMapper<HuishoubaojiaEntity> {
	
	List<HuishoubaojiaView> selectListView(@Param("ew") Wrapper<HuishoubaojiaEntity> wrapper);

	List<HuishoubaojiaView> selectListView(Pagination page,@Param("ew") Wrapper<HuishoubaojiaEntity> wrapper);
	
	HuishoubaojiaView selectView(@Param("ew") Wrapper<HuishoubaojiaEntity> wrapper);
	

}
