package com.cl.entity.view;

import com.cl.entity.ZulinxuzuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
 

/**
 * 租赁续租
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@TableName("zulinxuzu")
public class ZulinxuzuView  extends ZulinxuzuEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZulinxuzuView(){
	}
 
 	public ZulinxuzuView(ZulinxuzuEntity zulinxuzuEntity){
 	try {
			BeanUtils.copyProperties(this, zulinxuzuEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}

}
