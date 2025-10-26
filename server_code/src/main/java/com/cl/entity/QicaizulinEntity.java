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
 * 器材租赁
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@TableName("qicaizulin")
public class QicaizulinEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public QicaizulinEntity() {
		
	}
	
	public QicaizulinEntity(T t) {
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
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 器材分类
	 */
					
	private String qicaifenlei;
	
	/**
	 * 租赁价格/天
	 */
					
	private Double zulinjiage;
	
	/**
	 * 押金
	 */
					
	private Double yajin;
	
	/**
	 * 数量
	 */
					
	private Double shuliang;
	
	/**
	 * 品牌
	 */
					
	private String pinpai;
	
	/**
	 * 型号
	 */
					
	private String xinghao;
	
	/**
	 * 器材参数
	 */
					
	private String qicaicanshu;
	
	/**
	 * 租赁须知
	 */
					
	private String zulinxuzhi;
	
	/**
	 * 器材详情
	 */
					
	private String qicaixiangqing;
	
	/**
	 * 收藏数量
	 */
					
	private Integer storeupnum;
	
	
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
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：器材分类
	 */
	public void setQicaifenlei(String qicaifenlei) {
		this.qicaifenlei = qicaifenlei;
	}
	/**
	 * 获取：器材分类
	 */
	public String getQicaifenlei() {
		return qicaifenlei;
	}
	/**
	 * 设置：租赁价格/天
	 */
	public void setZulinjiage(Double zulinjiage) {
		this.zulinjiage = zulinjiage;
	}
	/**
	 * 获取：租赁价格/天
	 */
	public Double getZulinjiage() {
		return zulinjiage;
	}
	/**
	 * 设置：押金
	 */
	public void setYajin(Double yajin) {
		this.yajin = yajin;
	}
	/**
	 * 获取：押金
	 */
	public Double getYajin() {
		return yajin;
	}
	/**
	 * 设置：数量
	 */
	public void setShuliang(Double shuliang) {
		this.shuliang = shuliang;
	}
	/**
	 * 获取：数量
	 */
	public Double getShuliang() {
		return shuliang;
	}
	/**
	 * 设置：品牌
	 */
	public void setPinpai(String pinpai) {
		this.pinpai = pinpai;
	}
	/**
	 * 获取：品牌
	 */
	public String getPinpai() {
		return pinpai;
	}
	/**
	 * 设置：型号
	 */
	public void setXinghao(String xinghao) {
		this.xinghao = xinghao;
	}
	/**
	 * 获取：型号
	 */
	public String getXinghao() {
		return xinghao;
	}
	/**
	 * 设置：器材参数
	 */
	public void setQicaicanshu(String qicaicanshu) {
		this.qicaicanshu = qicaicanshu;
	}
	/**
	 * 获取：器材参数
	 */
	public String getQicaicanshu() {
		return qicaicanshu;
	}
	/**
	 * 设置：租赁须知
	 */
	public void setZulinxuzhi(String zulinxuzhi) {
		this.zulinxuzhi = zulinxuzhi;
	}
	/**
	 * 获取：租赁须知
	 */
	public String getZulinxuzhi() {
		return zulinxuzhi;
	}
	/**
	 * 设置：器材详情
	 */
	public void setQicaixiangqing(String qicaixiangqing) {
		this.qicaixiangqing = qicaixiangqing;
	}
	/**
	 * 获取：器材详情
	 */
	public String getQicaixiangqing() {
		return qicaixiangqing;
	}
	/**
	 * 设置：收藏数量
	 */
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	/**
	 * 获取：收藏数量
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}

}
