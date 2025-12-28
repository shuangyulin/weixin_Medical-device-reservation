package com.entity.model;

import com.entity.YiliaoqixieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 医疗器械
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public class YiliaoqixieModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 器械名称
	 */
	
	private String qixiemingcheng;
		
	/**
	 * 器械类型
	 */
	
	private String qixieleixing;
		
	/**
	 * 器械照片
	 */
	
	private String qixiezhaopian;
		
	/**
	 * 租用费用/天
	 */
	
	private Double zuyongfeiyong;
		
	/**
	 * 器械简介
	 */
	
	private String qixiejianjie;
		
	/**
	 * 器械详情
	 */
	
	private String qixiexiangqing;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：器械名称
	 */
	 
	public void setQixiemingcheng(String qixiemingcheng) {
		this.qixiemingcheng = qixiemingcheng;
	}
	
	/**
	 * 获取：器械名称
	 */
	public String getQixiemingcheng() {
		return qixiemingcheng;
	}
				
	
	/**
	 * 设置：器械类型
	 */
	 
	public void setQixieleixing(String qixieleixing) {
		this.qixieleixing = qixieleixing;
	}
	
	/**
	 * 获取：器械类型
	 */
	public String getQixieleixing() {
		return qixieleixing;
	}
				
	
	/**
	 * 设置：器械照片
	 */
	 
	public void setQixiezhaopian(String qixiezhaopian) {
		this.qixiezhaopian = qixiezhaopian;
	}
	
	/**
	 * 获取：器械照片
	 */
	public String getQixiezhaopian() {
		return qixiezhaopian;
	}
				
	
	/**
	 * 设置：租用费用/天
	 */
	 
	public void setZuyongfeiyong(Double zuyongfeiyong) {
		this.zuyongfeiyong = zuyongfeiyong;
	}
	
	/**
	 * 获取：租用费用/天
	 */
	public Double getZuyongfeiyong() {
		return zuyongfeiyong;
	}
				
	
	/**
	 * 设置：器械简介
	 */
	 
	public void setQixiejianjie(String qixiejianjie) {
		this.qixiejianjie = qixiejianjie;
	}
	
	/**
	 * 获取：器械简介
	 */
	public String getQixiejianjie() {
		return qixiejianjie;
	}
				
	
	/**
	 * 设置：器械详情
	 */
	 
	public void setQixiexiangqing(String qixiexiangqing) {
		this.qixiexiangqing = qixiexiangqing;
	}
	
	/**
	 * 获取：器械详情
	 */
	public String getQixiexiangqing() {
		return qixiexiangqing;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
