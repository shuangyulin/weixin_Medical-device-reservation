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
 * 租用预订
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
@TableName("zuyongyuding")
public class ZuyongyudingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZuyongyudingEntity() {
		
	}
	
	public ZuyongyudingEntity(T t) {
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
	 * 开始时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date kaishishijian;
	
	/**
	 * 结束时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date jieshushijian;
	
	/**
	 * 租赁天数
	 */
					
	private Integer zulintianshu;
	
	/**
	 * 应付金额
	 */
					
	private Double yingfujine;
	
	/**
	 * 备注
	 */
					
	private String beizhu;
	
	/**
	 * 用户账号
	 */
					
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
					
	private String yonghuxingming;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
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
	 * 设置：开始时间
	 */
	public void setKaishishijian(Date kaishishijian) {
		this.kaishishijian = kaishishijian;
	}
	/**
	 * 获取：开始时间
	 */
	public Date getKaishishijian() {
		return kaishishijian;
	}
	/**
	 * 设置：结束时间
	 */
	public void setJieshushijian(Date jieshushijian) {
		this.jieshushijian = jieshushijian;
	}
	/**
	 * 获取：结束时间
	 */
	public Date getJieshushijian() {
		return jieshushijian;
	}
	/**
	 * 设置：租赁天数
	 */
	public void setZulintianshu(Integer zulintianshu) {
		this.zulintianshu = zulintianshu;
	}
	/**
	 * 获取：租赁天数
	 */
	public Integer getZulintianshu() {
		return zulintianshu;
	}
	/**
	 * 设置：应付金额
	 */
	public void setYingfujine(Double yingfujine) {
		this.yingfujine = yingfujine;
	}
	/**
	 * 获取：应付金额
	 */
	public Double getYingfujine() {
		return yingfujine;
	}
	/**
	 * 设置：备注
	 */
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	/**
	 * 获取：备注
	 */
	public String getBeizhu() {
		return beizhu;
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
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：审核回复
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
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
