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

import com.cl.entity.QicaihuishouEntity;
import com.cl.entity.view.QicaihuishouView;

import com.cl.service.QicaihuishouService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 器材回收
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/qicaihuishou")
public class QicaihuishouController {
    @Autowired
    private QicaihuishouService qicaihuishouService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QicaihuishouEntity qicaihuishou,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			qicaihuishou.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<QicaihuishouEntity> ew = new EntityWrapper<QicaihuishouEntity>();

		PageUtils page = qicaihuishouService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qicaihuishou), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,QicaihuishouEntity qicaihuishou, 
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			qicaihuishou.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<QicaihuishouEntity> ew = new EntityWrapper<QicaihuishouEntity>();

		PageUtils page = qicaihuishouService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qicaihuishou), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QicaihuishouEntity qicaihuishou){
       	EntityWrapper<QicaihuishouEntity> ew = new EntityWrapper<QicaihuishouEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qicaihuishou, "qicaihuishou")); 
        return R.ok().put("data", qicaihuishouService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QicaihuishouEntity qicaihuishou){
        EntityWrapper< QicaihuishouEntity> ew = new EntityWrapper< QicaihuishouEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qicaihuishou, "qicaihuishou")); 
		QicaihuishouView qicaihuishouView =  qicaihuishouService.selectView(ew);
		return R.ok("查询器材回收成功").put("data", qicaihuishouView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QicaihuishouEntity qicaihuishou = qicaihuishouService.selectById(id);
        return R.ok().put("data", qicaihuishou);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QicaihuishouEntity qicaihuishou = qicaihuishouService.selectById(id);
        return R.ok().put("data", qicaihuishou);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody QicaihuishouEntity qicaihuishou, HttpServletRequest request){
    	qicaihuishou.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(qicaihuishou);
        qicaihuishouService.insert(qicaihuishou);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody QicaihuishouEntity qicaihuishou, HttpServletRequest request){
    	qicaihuishou.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(qicaihuishou);
    	qicaihuishou.setUserid((Long)request.getSession().getAttribute("userId"));
        qicaihuishouService.insert(qicaihuishou);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody QicaihuishouEntity qicaihuishou, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qicaihuishou);
        qicaihuishouService.updateById(qicaihuishou);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        qicaihuishouService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
