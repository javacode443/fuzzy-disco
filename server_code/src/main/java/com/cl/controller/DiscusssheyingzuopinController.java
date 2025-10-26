package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.DiscusssheyingzuopinEntity;
import com.cl.entity.view.DiscusssheyingzuopinView;

import com.cl.service.DiscusssheyingzuopinService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 摄影作品评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/discusssheyingzuopin")
public class DiscusssheyingzuopinController {
    @Autowired
    private DiscusssheyingzuopinService discusssheyingzuopinService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscusssheyingzuopinEntity discusssheyingzuopin,
		HttpServletRequest request){
        EntityWrapper<DiscusssheyingzuopinEntity> ew = new EntityWrapper<DiscusssheyingzuopinEntity>();

		PageUtils page = discusssheyingzuopinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusssheyingzuopin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscusssheyingzuopinEntity discusssheyingzuopin, 
		HttpServletRequest request){
        EntityWrapper<DiscusssheyingzuopinEntity> ew = new EntityWrapper<DiscusssheyingzuopinEntity>();

		PageUtils page = discusssheyingzuopinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusssheyingzuopin), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscusssheyingzuopinEntity discusssheyingzuopin){
       	EntityWrapper<DiscusssheyingzuopinEntity> ew = new EntityWrapper<DiscusssheyingzuopinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusssheyingzuopin, "discusssheyingzuopin")); 
        return R.ok().put("data", discusssheyingzuopinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusssheyingzuopinEntity discusssheyingzuopin){
        EntityWrapper< DiscusssheyingzuopinEntity> ew = new EntityWrapper< DiscusssheyingzuopinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusssheyingzuopin, "discusssheyingzuopin")); 
		DiscusssheyingzuopinView discusssheyingzuopinView =  discusssheyingzuopinService.selectView(ew);
		return R.ok("查询摄影作品评论表成功").put("data", discusssheyingzuopinView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscusssheyingzuopinEntity discusssheyingzuopin = discusssheyingzuopinService.selectById(id);
        return R.ok().put("data", discusssheyingzuopin);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscusssheyingzuopinEntity discusssheyingzuopin = discusssheyingzuopinService.selectById(id);
        return R.ok().put("data", discusssheyingzuopin);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscusssheyingzuopinEntity discusssheyingzuopin, HttpServletRequest request){
    	discusssheyingzuopin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(discusssheyingzuopin);
        discusssheyingzuopinService.insert(discusssheyingzuopin);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscusssheyingzuopinEntity discusssheyingzuopin, HttpServletRequest request){
    	discusssheyingzuopin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(discusssheyingzuopin);
        discusssheyingzuopinService.insert(discusssheyingzuopin);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DiscusssheyingzuopinEntity discusssheyingzuopin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusssheyingzuopin);
        discusssheyingzuopinService.updateById(discusssheyingzuopin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discusssheyingzuopinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
