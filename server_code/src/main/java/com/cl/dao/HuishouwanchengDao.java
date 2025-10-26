package com.cl.dao;

import com.cl.entity.HuishouwanchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.HuishouwanchengView;


/**
 * 回收完成
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface HuishouwanchengDao extends BaseMapper<HuishouwanchengEntity> {
	
	List<HuishouwanchengView> selectListView(@Param("ew") Wrapper<HuishouwanchengEntity> wrapper);

	List<HuishouwanchengView> selectListView(Pagination page,@Param("ew") Wrapper<HuishouwanchengEntity> wrapper);
	
	HuishouwanchengView selectView(@Param("ew") Wrapper<HuishouwanchengEntity> wrapper);
	

}
