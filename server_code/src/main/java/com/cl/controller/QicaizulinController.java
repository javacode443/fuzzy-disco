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

import com.cl.entity.QicaizulinEntity;
import com.cl.entity.view.QicaizulinView;

import com.cl.service.QicaizulinService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 器材租赁
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/qicaizulin")
public class QicaizulinController {
    @Autowired
    private QicaizulinService qicaizulinService;

    @Autowired
    private StoreupService storeupService;

    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QicaizulinEntity qicaizulin,
		HttpServletRequest request){
        EntityWrapper<QicaizulinEntity> ew = new EntityWrapper<QicaizulinEntity>();

		PageUtils page = qicaizulinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qicaizulin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QicaizulinEntity qicaizulin, 
		HttpServletRequest request){
        EntityWrapper<QicaizulinEntity> ew = new EntityWrapper<QicaizulinEntity>();

		PageUtils page = qicaizulinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qicaizulin), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QicaizulinEntity qicaizulin){
       	EntityWrapper<QicaizulinEntity> ew = new EntityWrapper<QicaizulinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qicaizulin, "qicaizulin")); 
        return R.ok().put("data", qicaizulinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QicaizulinEntity qicaizulin){
        EntityWrapper< QicaizulinEntity> ew = new EntityWrapper< QicaizulinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qicaizulin, "qicaizulin")); 
		QicaizulinView qicaizulinView =  qicaizulinService.selectView(ew);
		return R.ok("查询器材租赁成功").put("data", qicaizulinView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QicaizulinEntity qicaizulin = qicaizulinService.selectById(id);
        return R.ok().put("data", qicaizulin);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QicaizulinEntity qicaizulin = qicaizulinService.selectById(id);
        return R.ok().put("data", qicaizulin);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QicaizulinEntity qicaizulin, HttpServletRequest request){
    	qicaizulin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(qicaizulin);
        qicaizulinService.insert(qicaizulin);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QicaizulinEntity qicaizulin, HttpServletRequest request){
    	qicaizulin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(qicaizulin);
        qicaizulinService.insert(qicaizulin);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QicaizulinEntity qicaizulin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qicaizulin);
        qicaizulinService.updateById(qicaizulin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        qicaizulinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
