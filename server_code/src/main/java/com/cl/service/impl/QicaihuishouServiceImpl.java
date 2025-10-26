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


import com.cl.dao.QicaihuishouDao;
import com.cl.entity.QicaihuishouEntity;
import com.cl.service.QicaihuishouService;
import com.cl.entity.view.QicaihuishouView;

@Service("qicaihuishouService")
public class QicaihuishouServiceImpl extends ServiceImpl<QicaihuishouDao, QicaihuishouEntity> implements QicaihuishouService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QicaihuishouEntity> page = this.selectPage(
                new Query<QicaihuishouEntity>(params).getPage(),
                new EntityWrapper<QicaihuishouEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QicaihuishouEntity> wrapper) {
		  Page<QicaihuishouView> page =new Query<QicaihuishouView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<QicaihuishouView> selectListView(Wrapper<QicaihuishouEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QicaihuishouView selectView(Wrapper<QicaihuishouEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
