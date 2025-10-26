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

import com.cl.entity.DiscussqicaibaikeEntity;
import com.cl.entity.view.DiscussqicaibaikeView;

import com.cl.service.DiscussqicaibaikeService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 器材百科评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/discussqicaibaike")
public class DiscussqicaibaikeController {
    @Autowired
    private DiscussqicaibaikeService discussqicaibaikeService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussqicaibaikeEntity discussqicaibaike,
		HttpServletRequest request){
        EntityWrapper<DiscussqicaibaikeEntity> ew = new EntityWrapper<DiscussqicaibaikeEntity>();

		PageUtils page = discussqicaibaikeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqicaibaike), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussqicaibaikeEntity discussqicaibaike, 
		HttpServletRequest request){
        EntityWrapper<DiscussqicaibaikeEntity> ew = new EntityWrapper<DiscussqicaibaikeEntity>();

		PageUtils page = discussqicaibaikeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqicaibaike), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussqicaibaikeEntity discussqicaibaike){
       	EntityWrapper<DiscussqicaibaikeEntity> ew = new EntityWrapper<DiscussqicaibaikeEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussqicaibaike, "discussqicaibaike")); 
        return R.ok().put("data", discussqicaibaikeService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussqicaibaikeEntity discussqicaibaike){
        EntityWrapper< DiscussqicaibaikeEntity> ew = new EntityWrapper< DiscussqicaibaikeEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussqicaibaike, "discussqicaibaike")); 
		DiscussqicaibaikeView discussqicaibaikeView =  discussqicaibaikeService.selectView(ew);
		return R.ok("查询器材百科评论表成功").put("data", discussqicaibaikeView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussqicaibaikeEntity discussqicaibaike = discussqicaibaikeService.selectById(id);
        return R.ok().put("data", discussqicaibaike);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussqicaibaikeEntity discussqicaibaike = discussqicaibaikeService.selectById(id);
        return R.ok().put("data", discussqicaibaike);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussqicaibaikeEntity discussqicaibaike, HttpServletRequest request){
    	discussqicaibaike.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(discussqicaibaike);
        discussqicaibaikeService.insert(discussqicaibaike);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussqicaibaikeEntity discussqicaibaike, HttpServletRequest request){
    	discussqicaibaike.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(discussqicaibaike);
        discussqicaibaikeService.insert(discussqicaibaike);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DiscussqicaibaikeEntity discussqicaibaike, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussqicaibaike);
        discussqicaibaikeService.updateById(discussqicaibaike);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussqicaibaikeService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
