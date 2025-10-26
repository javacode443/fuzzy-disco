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


import com.cl.dao.HuishouwanchengDao;
import com.cl.entity.HuishouwanchengEntity;
import com.cl.service.HuishouwanchengService;
import com.cl.entity.view.HuishouwanchengView;

@Service("huishouwanchengService")
public class HuishouwanchengServiceImpl extends ServiceImpl<HuishouwanchengDao, HuishouwanchengEntity> implements HuishouwanchengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuishouwanchengEntity> page = this.selectPage(
                new Query<HuishouwanchengEntity>(params).getPage(),
                new EntityWrapper<HuishouwanchengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuishouwanchengEntity> wrapper) {
		  Page<HuishouwanchengView> page =new Query<HuishouwanchengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<HuishouwanchengView> selectListView(Wrapper<HuishouwanchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuishouwanchengView selectView(Wrapper<HuishouwanchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
