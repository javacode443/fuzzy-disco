package com.cl.entity.view;

import com.cl.entity.DiscussqicaizulinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
 

/**
 * 器材租赁评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-12-04 19:31:41
 */
@TableName("discussqicaizulin")
public class DiscussqicaizulinView  extends DiscussqicaizulinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussqicaizulinView(){
	}
 
 	public DiscussqicaizulinView(DiscussqicaizulinEntity discussqicaizulinEntity){
 	try {
			BeanUtils.copyProperties(this, discussqicaizulinEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}

}
