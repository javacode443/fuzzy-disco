package com.cl.dao;

import com.cl.entity.ZulincheEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZulincheView;


/**
 * 租赁车
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface ZulincheDao extends BaseMapper<ZulincheEntity> {
	
	List<ZulincheView> selectListView(@Param("ew") Wrapper<ZulincheEntity> wrapper);

	List<ZulincheView> selectListView(Pagination page,@Param("ew") Wrapper<ZulincheEntity> wrapper);
	
	ZulincheView selectView(@Param("ew") Wrapper<ZulincheEntity> wrapper);
	

}
