package com.cl.dao;

import com.cl.entity.QicaibaikeEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QicaibaikeView;


/**
 * 器材百科
 * 
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
public interface QicaibaikeDao extends BaseMapper<QicaibaikeEntity> {
	
	List<QicaibaikeView> selectListView(@Param("ew") Wrapper<QicaibaikeEntity> wrapper);

	List<QicaibaikeView> selectListView(Pagination page,@Param("ew") Wrapper<QicaibaikeEntity> wrapper);
	
	QicaibaikeView selectView(@Param("ew") Wrapper<QicaibaikeEntity> wrapper);
	

}
