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


import com.cl.dao.ZulinxuzuDao;
import com.cl.entity.ZulinxuzuEntity;
import com.cl.service.ZulinxuzuService;
import com.cl.entity.view.ZulinxuzuView;

@Service("zulinxuzuService")
public class ZulinxuzuServiceImpl extends ServiceImpl<ZulinxuzuDao, ZulinxuzuEntity> implements ZulinxuzuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZulinxuzuEntity> page = this.selectPage(
                new Query<ZulinxuzuEntity>(params).getPage(),
                new EntityWrapper<ZulinxuzuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZulinxuzuEntity> wrapper) {
		  Page<ZulinxuzuView> page =new Query<ZulinxuzuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZulinxuzuView> selectListView(Wrapper<ZulinxuzuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZulinxuzuView selectView(Wrapper<ZulinxuzuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
