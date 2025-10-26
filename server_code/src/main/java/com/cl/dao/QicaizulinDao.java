package com.cl.dao;

import com.cl.entity.QicaizulinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QicaizulinView;


/**
 * 器材租赁
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface QicaizulinDao extends BaseMapper<QicaizulinEntity> {
	
	List<QicaizulinView> selectListView(@Param("ew") Wrapper<QicaizulinEntity> wrapper);

	List<QicaizulinView> selectListView(Pagination page,@Param("ew") Wrapper<QicaizulinEntity> wrapper);
	
	QicaizulinView selectView(@Param("ew") Wrapper<QicaizulinEntity> wrapper);
	

}
