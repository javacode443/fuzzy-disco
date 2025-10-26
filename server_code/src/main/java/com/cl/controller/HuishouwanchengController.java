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

import com.cl.entity.HuishouwanchengEntity;
import com.cl.entity.view.HuishouwanchengView;

import com.cl.service.HuishouwanchengService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 回收完成
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/huishouwancheng")
public class HuishouwanchengController {
    @Autowired
    private HuishouwanchengService huishouwanchengService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuishouwanchengEntity huishouwancheng,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			huishouwancheng.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HuishouwanchengEntity> ew = new EntityWrapper<HuishouwanchengEntity>();

		PageUtils page = huishouwanchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishouwancheng), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuishouwanchengEntity huishouwancheng, 
		HttpServletRequest request){
        EntityWrapper<HuishouwanchengEntity> ew = new EntityWrapper<HuishouwanchengEntity>();

		PageUtils page = huishouwanchengService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishouwancheng), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuishouwanchengEntity huishouwancheng){
       	EntityWrapper<HuishouwanchengEntity> ew = new EntityWrapper<HuishouwanchengEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huishouwancheng, "huishouwancheng")); 
        return R.ok().put("data", huishouwanchengService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuishouwanchengEntity huishouwancheng){
        EntityWrapper< HuishouwanchengEntity> ew = new EntityWrapper< HuishouwanchengEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huishouwancheng, "huishouwancheng")); 
		HuishouwanchengView huishouwanchengView =  huishouwanchengService.selectView(ew);
		return R.ok("查询回收完成成功").put("data", huishouwanchengView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuishouwanchengEntity huishouwancheng = huishouwanchengService.selectById(id);
        return R.ok().put("data", huishouwancheng);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuishouwanchengEntity huishouwancheng = huishouwanchengService.selectById(id);
        return R.ok().put("data", huishouwancheng);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuishouwanchengEntity huishouwancheng, HttpServletRequest request){
    	huishouwancheng.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(huishouwancheng);
        huishouwanchengService.insert(huishouwancheng);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuishouwanchengEntity huishouwancheng, HttpServletRequest request){
    	huishouwancheng.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(huishouwancheng);
        huishouwanchengService.insert(huishouwancheng);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuishouwanchengEntity huishouwancheng, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huishouwancheng);
        huishouwanchengService.updateById(huishouwancheng);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huishouwanchengService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
