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
 * 器材回收
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@TableName("qicaihuishou")
public class QicaihuishouEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public QicaihuishouEntity() {
		
	}
	
	public QicaihuishouEntity(T t) {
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
	 * 配件是否齐全
	 */
					
	private String peijianshifouqiquan;
	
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
	 * 功能情况
	 */
					
	private String gongnengqingkuang;
	
	/**
	 * 提交时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date tijiaoshijian;
	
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
	 * 用户id
	 */
					
	private Long userid;
	
	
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
	 * 设置：配件是否齐全
	 */
	public void setPeijianshifouqiquan(String peijianshifouqiquan) {
		this.peijianshifouqiquan = peijianshifouqiquan;
	}
	/**
	 * 获取：配件是否齐全
	 */
	public String getPeijianshifouqiquan() {
		return peijianshifouqiquan;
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
	 * 设置：功能情况
	 */
	public void setGongnengqingkuang(String gongnengqingkuang) {
		this.gongnengqingkuang = gongnengqingkuang;
	}
	/**
	 * 获取：功能情况
	 */
	public String getGongnengqingkuang() {
		return gongnengqingkuang;
	}
	/**
	 * 设置：提交时间
	 */
	public void setTijiaoshijian(Date tijiaoshijian) {
		this.tijiaoshijian = tijiaoshijian;
	}
	/**
	 * 获取：提交时间
	 */
	public Date getTijiaoshijian() {
		return tijiaoshijian;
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
	 * 设置：用户id
	 */
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	/**
	 * 获取：用户id
	 */
	public Long getUserid() {
		return userid;
	}

}
