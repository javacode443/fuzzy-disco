package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.QicaibaikeDao;
import com.cl.entity.QicaibaikeEntity;
import com.cl.service.QicaibaikeService;
import com.cl.entity.view.QicaibaikeView;

@Service("qicaibaikeService")
public class QicaibaikeServiceImpl extends ServiceImpl<QicaibaikeDao, QicaibaikeEntity> implements QicaibaikeService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QicaibaikeEntity> page = this.selectPage(
                new Query<QicaibaikeEntity>(params).getPage(),
                new EntityWrapper<QicaibaikeEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QicaibaikeEntity> wrapper) {
		  Page<QicaibaikeView> page =new Query<QicaibaikeView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<QicaibaikeView> selectListView(Wrapper<QicaibaikeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QicaibaikeView selectView(Wrapper<QicaibaikeEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
