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

import com.cl.entity.SunhuaituihuiEntity;
import com.cl.entity.view.SunhuaituihuiView;

import com.cl.service.SunhuaituihuiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 损坏退回
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/sunhuaituihui")
public class SunhuaituihuiController {
    @Autowired
    private SunhuaituihuiService sunhuaituihuiService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SunhuaituihuiEntity sunhuaituihui,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			sunhuaituihui.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<SunhuaituihuiEntity> ew = new EntityWrapper<SunhuaituihuiEntity>();

		PageUtils page = sunhuaituihuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sunhuaituihui), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,SunhuaituihuiEntity sunhuaituihui, 
		HttpServletRequest request){
        EntityWrapper<SunhuaituihuiEntity> ew = new EntityWrapper<SunhuaituihuiEntity>();

		PageUtils page = sunhuaituihuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sunhuaituihui), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SunhuaituihuiEntity sunhuaituihui){
       	EntityWrapper<SunhuaituihuiEntity> ew = new EntityWrapper<SunhuaituihuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( sunhuaituihui, "sunhuaituihui")); 
        return R.ok().put("data", sunhuaituihuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SunhuaituihuiEntity sunhuaituihui){
        EntityWrapper< SunhuaituihuiEntity> ew = new EntityWrapper< SunhuaituihuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( sunhuaituihui, "sunhuaituihui")); 
		SunhuaituihuiView sunhuaituihuiView =  sunhuaituihuiService.selectView(ew);
		return R.ok("查询损坏退回成功").put("data", sunhuaituihuiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SunhuaituihuiEntity sunhuaituihui = sunhuaituihuiService.selectById(id);
        return R.ok().put("data", sunhuaituihui);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SunhuaituihuiEntity sunhuaituihui = sunhuaituihuiService.selectById(id);
        return R.ok().put("data", sunhuaituihui);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SunhuaituihuiEntity sunhuaituihui, HttpServletRequest request){
    	sunhuaituihui.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(sunhuaituihui);
        sunhuaituihuiService.insert(sunhuaituihui);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SunhuaituihuiEntity sunhuaituihui, HttpServletRequest request){
    	sunhuaituihui.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(sunhuaituihui);
        sunhuaituihuiService.insert(sunhuaituihui);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SunhuaituihuiEntity sunhuaituihui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sunhuaituihui);
        sunhuaituihuiService.updateById(sunhuaituihui);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        sunhuaituihuiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
