package com.entity.view;

import com.entity.GuihaixiaoduEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 归还消毒
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
@TableName("guihaixiaodu")
public class GuihaixiaoduView  extends GuihaixiaoduEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GuihaixiaoduView(){
	}
 
 	public GuihaixiaoduView(GuihaixiaoduEntity guihaixiaoduEntity){
 	try {
			BeanUtils.copyProperties(this, guihaixiaoduEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
