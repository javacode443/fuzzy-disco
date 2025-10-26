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


import com.cl.dao.ZulincheDao;
import com.cl.entity.ZulincheEntity;
import com.cl.service.ZulincheService;
import com.cl.entity.view.ZulincheView;

@Service("zulincheService")
public class ZulincheServiceImpl extends ServiceImpl<ZulincheDao, ZulincheEntity> implements ZulincheService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZulincheEntity> page = this.selectPage(
                new Query<ZulincheEntity>(params).getPage(),
                new EntityWrapper<ZulincheEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZulincheEntity> wrapper) {
		  Page<ZulincheView> page =new Query<ZulincheView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZulincheView> selectListView(Wrapper<ZulincheEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZulincheView selectView(Wrapper<ZulincheEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
