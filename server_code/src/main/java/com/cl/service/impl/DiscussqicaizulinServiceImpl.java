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


import com.cl.dao.DiscussqicaizulinDao;
import com.cl.entity.DiscussqicaizulinEntity;
import com.cl.service.DiscussqicaizulinService;
import com.cl.entity.view.DiscussqicaizulinView;

@Service("discussqicaizulinService")
public class DiscussqicaizulinServiceImpl extends ServiceImpl<DiscussqicaizulinDao, DiscussqicaizulinEntity> implements DiscussqicaizulinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussqicaizulinEntity> page = this.selectPage(
                new Query<DiscussqicaizulinEntity>(params).getPage(),
                new EntityWrapper<DiscussqicaizulinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussqicaizulinEntity> wrapper) {
		  Page<DiscussqicaizulinView> page =new Query<DiscussqicaizulinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussqicaizulinView> selectListView(Wrapper<DiscussqicaizulinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussqicaizulinView selectView(Wrapper<DiscussqicaizulinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
