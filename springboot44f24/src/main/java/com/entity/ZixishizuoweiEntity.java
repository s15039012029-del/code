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
 * 自习室座位
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
@TableName("zixishizuowei")
public class ZixishizuoweiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZixishizuoweiEntity() {
		
	}
	
	public ZixishizuoweiEntity(T t) {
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
	 * 自习室编号
	 */
					
	private String zixishibianhao;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 自习室位置
	 */
					
	private String zixishiweizhi;
	
	/**
	 * 座位号
	 */
					
	private Integer zuoweihao;
	
	/**
	 * 状态
	 */
					
	private String zhuangtai;
	
	/**
	 * 营业时间
	 */
					
	private String yingyeshijian;
	
	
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
	 * 设置：自习室编号
	 */
	public void setZixishibianhao(String zixishibianhao) {
		this.zixishibianhao = zixishibianhao;
	}
	/**
	 * 获取：自习室编号
	 */
	public String getZixishibianhao() {
		return zixishibianhao;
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
	 * 设置：自习室位置
	 */
	public void setZixishiweizhi(String zixishiweizhi) {
		this.zixishiweizhi = zixishiweizhi;
	}
	/**
	 * 获取：自习室位置
	 */
	public String getZixishiweizhi() {
		return zixishiweizhi;
	}
	/**
	 * 设置：座位号
	 */
	public void setZuoweihao(Integer zuoweihao) {
		this.zuoweihao = zuoweihao;
	}
	/**
	 * 获取：座位号
	 */
	public Integer getZuoweihao() {
		return zuoweihao;
	}
	/**
	 * 设置：状态
	 */
	public void setZhuangtai(String zhuangtai) {
		this.zhuangtai = zhuangtai;
	}
	/**
	 * 获取：状态
	 */
	public String getZhuangtai() {
		return zhuangtai;
	}
	/**
	 * 设置：营业时间
	 */
	public void setYingyeshijian(String yingyeshijian) {
		this.yingyeshijian = yingyeshijian;
	}
	/**
	 * 获取：营业时间
	 */
	public String getYingyeshijian() {
		return yingyeshijian;
	}

}
