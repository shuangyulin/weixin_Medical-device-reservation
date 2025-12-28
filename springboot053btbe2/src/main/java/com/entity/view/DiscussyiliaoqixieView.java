package com.entity.view;

import com.entity.DiscussyiliaoqixieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 医疗器械评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-16 16:05:43
 */
@TableName("discussyiliaoqixie")
public class DiscussyiliaoqixieView  extends DiscussyiliaoqixieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussyiliaoqixieView(){
	}
 
 	public DiscussyiliaoqixieView(DiscussyiliaoqixieEntity discussyiliaoqixieEntity){
 	try {
			BeanUtils.copyProperties(this, discussyiliaoqixieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
