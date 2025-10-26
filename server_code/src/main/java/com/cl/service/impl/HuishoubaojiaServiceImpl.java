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


import com.cl.dao.HuishoubaojiaDao;
import com.cl.entity.HuishoubaojiaEntity;
import com.cl.service.HuishoubaojiaService;
import com.cl.entity.view.HuishoubaojiaView;

@Service("huishoubaojiaService")
public class HuishoubaojiaServiceImpl extends ServiceImpl<HuishoubaojiaDao, HuishoubaojiaEntity> implements HuishoubaojiaService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuishoubaojiaEntity> page = this.selectPage(
                new Query<HuishoubaojiaEntity>(params).getPage(),
                new EntityWrapper<HuishoubaojiaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuishoubaojiaEntity> wrapper) {
		  Page<HuishoubaojiaView> page =new Query<HuishoubaojiaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<HuishoubaojiaView> selectListView(Wrapper<HuishoubaojiaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuishoubaojiaView selectView(Wrapper<HuishoubaojiaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
