package com.entity;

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
 * 医疗器械
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
@TableName("yiliaoqixie")
public class YiliaoqixieEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YiliaoqixieEntity() {
		
	}
	
	public YiliaoqixieEntity(T t) {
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
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 器械编号
	 */
					
	private String qixiebianhao;
	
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
	 * 设置：器械编号
	 */
	public void setQixiebianhao(String qixiebianhao) {
		this.qixiebianhao = qixiebianhao;
	}
	/**
	 * 获取：器械编号
	 */
	public String getQixiebianhao() {
		return qixiebianhao;
	}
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
