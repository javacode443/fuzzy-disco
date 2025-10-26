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

import com.cl.entity.HuishoubaojiaEntity;
import com.cl.entity.view.HuishoubaojiaView;

import com.cl.service.HuishoubaojiaService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 回收报价
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@RestController
@RequestMapping("/huishoubaojia")
public class HuishoubaojiaController {
    @Autowired
    private HuishoubaojiaService huishoubaojiaService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuishoubaojiaEntity huishoubaojia,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			huishoubaojia.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HuishoubaojiaEntity> ew = new EntityWrapper<HuishoubaojiaEntity>();

		PageUtils page = huishoubaojiaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishoubaojia), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuishoubaojiaEntity huishoubaojia, 
		HttpServletRequest request){
        EntityWrapper<HuishoubaojiaEntity> ew = new EntityWrapper<HuishoubaojiaEntity>();

		PageUtils page = huishoubaojiaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huishoubaojia), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuishoubaojiaEntity huishoubaojia){
       	EntityWrapper<HuishoubaojiaEntity> ew = new EntityWrapper<HuishoubaojiaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huishoubaojia, "huishoubaojia")); 
        return R.ok().put("data", huishoubaojiaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuishoubaojiaEntity huishoubaojia){
        EntityWrapper< HuishoubaojiaEntity> ew = new EntityWrapper< HuishoubaojiaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huishoubaojia, "huishoubaojia")); 
		HuishoubaojiaView huishoubaojiaView =  huishoubaojiaService.selectView(ew);
		return R.ok("查询回收报价成功").put("data", huishoubaojiaView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuishoubaojiaEntity huishoubaojia = huishoubaojiaService.selectById(id);
        return R.ok().put("data", huishoubaojia);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuishoubaojiaEntity huishoubaojia = huishoubaojiaService.selectById(id);
        return R.ok().put("data", huishoubaojia);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuishoubaojiaEntity huishoubaojia, HttpServletRequest request){
    	huishoubaojia.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(huishoubaojia);
        huishoubaojiaService.insert(huishoubaojia);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuishoubaojiaEntity huishoubaojia, HttpServletRequest request){
    	huishoubaojia.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(huishoubaojia);
        huishoubaojiaService.insert(huishoubaojia);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuishoubaojiaEntity huishoubaojia, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huishoubaojia);
        huishoubaojiaService.updateById(huishoubaojia);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<HuishoubaojiaEntity> list = new ArrayList<HuishoubaojiaEntity>();
        for(Long id : ids) {
            HuishoubaojiaEntity huishoubaojia = huishoubaojiaService.selectById(id);
            huishoubaojia.setSfsh(sfsh);
            huishoubaojia.setShhf(shhf);
            list.add(huishoubaojia);
        }
        huishoubaojiaService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huishoubaojiaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
