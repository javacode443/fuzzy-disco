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

import com.cl.entity.DiscussqicaizulinEntity;
import com.cl.entity.view.DiscussqicaizulinView;

import com.cl.service.DiscussqicaizulinService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 器材租赁评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/discussqicaizulin")
public class DiscussqicaizulinController {
    @Autowired
    private DiscussqicaizulinService discussqicaizulinService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussqicaizulinEntity discussqicaizulin,
		HttpServletRequest request){
        EntityWrapper<DiscussqicaizulinEntity> ew = new EntityWrapper<DiscussqicaizulinEntity>();

		PageUtils page = discussqicaizulinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqicaizulin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussqicaizulinEntity discussqicaizulin, 
		HttpServletRequest request){
        EntityWrapper<DiscussqicaizulinEntity> ew = new EntityWrapper<DiscussqicaizulinEntity>();

		PageUtils page = discussqicaizulinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussqicaizulin), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussqicaizulinEntity discussqicaizulin){
       	EntityWrapper<DiscussqicaizulinEntity> ew = new EntityWrapper<DiscussqicaizulinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussqicaizulin, "discussqicaizulin")); 
        return R.ok().put("data", discussqicaizulinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussqicaizulinEntity discussqicaizulin){
        EntityWrapper< DiscussqicaizulinEntity> ew = new EntityWrapper< DiscussqicaizulinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussqicaizulin, "discussqicaizulin")); 
		DiscussqicaizulinView discussqicaizulinView =  discussqicaizulinService.selectView(ew);
		return R.ok("查询器材租赁评论表成功").put("data", discussqicaizulinView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussqicaizulinEntity discussqicaizulin = discussqicaizulinService.selectById(id);
        return R.ok().put("data", discussqicaizulin);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussqicaizulinEntity discussqicaizulin = discussqicaizulinService.selectById(id);
        return R.ok().put("data", discussqicaizulin);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussqicaizulinEntity discussqicaizulin, HttpServletRequest request){
    	discussqicaizulin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(discussqicaizulin);
        discussqicaizulinService.insert(discussqicaizulin);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussqicaizulinEntity discussqicaizulin, HttpServletRequest request){
    	discussqicaizulin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(discussqicaizulin);
        discussqicaizulinService.insert(discussqicaizulin);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DiscussqicaizulinEntity discussqicaizulin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussqicaizulin);
        discussqicaizulinService.updateById(discussqicaizulin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussqicaizulinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
