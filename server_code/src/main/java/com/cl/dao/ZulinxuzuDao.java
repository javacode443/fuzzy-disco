package com.cl.dao;

import com.cl.entity.ZulinxuzuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZulinxuzuView;


/**
 * 租赁续租
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface ZulinxuzuDao extends BaseMapper<ZulinxuzuEntity> {
	
	List<ZulinxuzuView> selectListView(@Param("ew") Wrapper<ZulinxuzuEntity> wrapper);

	List<ZulinxuzuView> selectListView(Pagination page,@Param("ew") Wrapper<ZulinxuzuEntity> wrapper);
	
	ZulinxuzuView selectView(@Param("ew") Wrapper<ZulinxuzuEntity> wrapper);
	

}
