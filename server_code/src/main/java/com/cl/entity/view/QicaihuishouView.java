package com.cl.entity.view;

import com.cl.entity.QicaihuishouEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
 

/**
 * 器材回收
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@TableName("qicaihuishou")
public class QicaihuishouView  extends QicaihuishouEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public QicaihuishouView(){
	}
 
 	public QicaihuishouView(QicaihuishouEntity qicaihuishouEntity){
 	try {
			BeanUtils.copyProperties(this, qicaihuishouEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}

}
