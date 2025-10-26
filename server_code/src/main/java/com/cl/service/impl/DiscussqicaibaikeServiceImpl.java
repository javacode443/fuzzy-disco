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


import com.cl.dao.DiscussqicaibaikeDao;
import com.cl.entity.DiscussqicaibaikeEntity;
import com.cl.service.DiscussqicaibaikeService;
import com.cl.entity.view.DiscussqicaibaikeView;

@Service("discussqicaibaikeService")
public class DiscussqicaibaikeServiceImpl extends ServiceImpl<DiscussqicaibaikeDao, DiscussqicaibaikeEntity> implements DiscussqicaibaikeService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussqicaibaikeEntity> page = this.selectPage(
                new Query<DiscussqicaibaikeEntity>(params).getPage(),
                new EntityWrapper<DiscussqicaibaikeEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussqicaibaikeEntity> wrapper) {
		  Page<DiscussqicaibaikeView> page =new Query<DiscussqicaibaikeView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussqicaibaikeView> selectListView(Wrapper<DiscussqicaibaikeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussqicaibaikeView selectView(Wrapper<DiscussqicaibaikeEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
