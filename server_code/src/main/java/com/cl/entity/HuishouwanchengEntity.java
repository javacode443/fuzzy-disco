package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 回收完成
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@TableName("huishouwancheng")
public class HuishouwanchengEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HuishouwanchengEntity() {
		
	}
	
	public HuishouwanchengEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 器材名称
	 */
					
	private String qicaimingcheng;
	
	/**
	 * 器材图片
	 */
					
	private String qicaitupian;
	
	/**
	 * 外观成色
	 */
					
	private String waiguanchengse;
	
	/**
	 * 有无拆修
	 */
					
	private String youwuchaixiu;
	
	/**
	 * 镜头霉斑
	 */
					
	private String jingtoumeiban;
	
	/**
	 * 镜片磨损
	 */
					
	private String jingpianmosun;
	
	/**
	 * 报价
	 */
					
	private Double baojia;
	
	/**
	 * 上门时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date shangmenshijian;
	
	/**
	 * 报价时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date baojiashijian;
	
	/**
	 * 收货地址
	 */
					
	private String shouhuodizhi;
	
	/**
	 * 用户账号
	 */
					
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
					
	private String yonghuxingming;
	
	/**
	 * 手机号码
	 */
					
	private String shoujihaoma;
	
	/**
	 * 收货时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date shouhuoshijian;
	
	/**
	 * 是否支付
	 */
					
	private String ispay;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：器材名称
	 */
	public void setQicaimingcheng(String qicaimingcheng) {
		this.qicaimingcheng = qicaimingcheng;
	}
	/**
	 * 获取：器材名称
	 */
	public String getQicaimingcheng() {
		return qicaimingcheng;
	}
	/**
	 * 设置：器材图片
	 */
	public void setQicaitupian(String qicaitupian) {
		this.qicaitupian = qicaitupian;
	}
	/**
	 * 获取：器材图片
	 */
	public String getQicaitupian() {
		return qicaitupian;
	}
	/**
	 * 设置：外观成色
	 */
	public void setWaiguanchengse(String waiguanchengse) {
		this.waiguanchengse = waiguanchengse;
	}
	/**
	 * 获取：外观成色
	 */
	public String getWaiguanchengse() {
		return waiguanchengse;
	}
	/**
	 * 设置：有无拆修
	 */
	public void setYouwuchaixiu(String youwuchaixiu) {
		this.youwuchaixiu = youwuchaixiu;
	}
	/**
	 * 获取：有无拆修
	 */
	public String getYouwuchaixiu() {
		return youwuchaixiu;
	}
	/**
	 * 设置：镜头霉斑
	 */
	public void setJingtoumeiban(String jingtoumeiban) {
		this.jingtoumeiban = jingtoumeiban;
	}
	/**
	 * 获取：镜头霉斑
	 */
	public String getJingtoumeiban() {
		return jingtoumeiban;
	}
	/**
	 * 设置：镜片磨损
	 */
	public void setJingpianmosun(String jingpianmosun) {
		this.jingpianmosun = jingpianmosun;
	}
	/**
	 * 获取：镜片磨损
	 */
	public String getJingpianmosun() {
		return jingpianmosun;
	}
	/**
	 * 设置：报价
	 */
	public void setBaojia(Double baojia) {
		this.baojia = baojia;
	}
	/**
	 * 获取：报价
	 */
	public Double getBaojia() {
		return baojia;
	}
	/**
	 * 设置：上门时间
	 */
	public void setShangmenshijian(Date shangmenshijian) {
		this.shangmenshijian = shangmenshijian;
	}
	/**
	 * 获取：上门时间
	 */
	public Date getShangmenshijian() {
		return shangmenshijian;
	}
	/**
	 * 设置：报价时间
	 */
	public void setBaojiashijian(Date baojiashijian) {
		this.baojiashijian = baojiashijian;
	}
	/**
	 * 获取：报价时间
	 */
	public Date getBaojiashijian() {
		return baojiashijian;
	}
	/**
	 * 设置：收货地址
	 */
	public void setShouhuodizhi(String shouhuodizhi) {
		this.shouhuodizhi = shouhuodizhi;
	}
	/**
	 * 获取：收货地址
	 */
	public String getShouhuodizhi() {
		return shouhuodizhi;
	}
	/**
	 * 设置：用户账号
	 */
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
	/**
	 * 设置：用户姓名
	 */
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
	/**
	 * 设置：手机号码
	 */
	public void setShoujihaoma(String shoujihaoma) {
		this.shoujihaoma = shoujihaoma;
	}
	/**
	 * 获取：手机号码
	 */
	public String getShoujihaoma() {
		return shoujihaoma;
	}
	/**
	 * 设置：收货时间
	 */
	public void setShouhuoshijian(Date shouhuoshijian) {
		this.shouhuoshijian = shouhuoshijian;
	}
	/**
	 * 获取：收货时间
	 */
	public Date getShouhuoshijian() {
		return shouhuoshijian;
	}
	/**
	 * 设置：是否支付
	 */
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}

}
