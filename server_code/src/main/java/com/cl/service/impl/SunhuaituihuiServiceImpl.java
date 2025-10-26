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


import com.cl.dao.SunhuaituihuiDao;
import com.cl.entity.SunhuaituihuiEntity;
import com.cl.service.SunhuaituihuiService;
import com.cl.entity.view.SunhuaituihuiView;

@Service("sunhuaituihuiService")
public class SunhuaituihuiServiceImpl extends ServiceImpl<SunhuaituihuiDao, SunhuaituihuiEntity> implements SunhuaituihuiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SunhuaituihuiEntity> page = this.selectPage(
                new Query<SunhuaituihuiEntity>(params).getPage(),
                new EntityWrapper<SunhuaituihuiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SunhuaituihuiEntity> wrapper) {
		  Page<SunhuaituihuiView> page =new Query<SunhuaituihuiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SunhuaituihuiView> selectListView(Wrapper<SunhuaituihuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SunhuaituihuiView selectView(Wrapper<SunhuaituihuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
