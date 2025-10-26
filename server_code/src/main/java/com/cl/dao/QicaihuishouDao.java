package com.cl.dao;

import com.cl.entity.QicaihuishouEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QicaihuishouView;


/**
 * 器材回收
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface QicaihuishouDao extends BaseMapper<QicaihuishouEntity> {
	
	List<QicaihuishouView> selectListView(@Param("ew") Wrapper<QicaihuishouEntity> wrapper);

	List<QicaihuishouView> selectListView(Pagination page,@Param("ew") Wrapper<QicaihuishouEntity> wrapper);
	
	QicaihuishouView selectView(@Param("ew") Wrapper<QicaihuishouEntity> wrapper);
	

}
