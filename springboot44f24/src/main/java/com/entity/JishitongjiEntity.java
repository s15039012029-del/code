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
 * 计时统计
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
@TableName("jishitongji")
public class JishitongjiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JishitongjiEntity() {
		
	}
	
	public JishitongjiEntity(T t) {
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
	 * 账号
	 */
					
	private String zhanghao;
	
	/**
	 * 姓名
	 */
					
	private String xingming;
	
	/**
	 * 使用总时长
	 */
					
	private Integer shiyongzongshizhang;
	
	/**
	 * 预约次数
	 */
					
	private Integer yuyuecishu;
	
	/**
	 * 违规统计
	 */
					
	private String weiguitongji;
	
	/**
	 * 占座统计
	 */
					
	private String zhanzuotongji;
	
	/**
	 * 统计日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date tongjiriqi;
	
	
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
	 * 设置：账号
	 */
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
	/**
	 * 设置：姓名
	 */
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
	/**
	 * 设置：使用总时长
	 */
	public void setShiyongzongshizhang(Integer shiyongzongshizhang) {
		this.shiyongzongshizhang = shiyongzongshizhang;
	}
	/**
	 * 获取：使用总时长
	 */
	public Integer getShiyongzongshizhang() {
		return shiyongzongshizhang;
	}
	/**
	 * 设置：预约次数
	 */
	public void setYuyuecishu(Integer yuyuecishu) {
		this.yuyuecishu = yuyuecishu;
	}
	/**
	 * 获取：预约次数
	 */
	public Integer getYuyuecishu() {
		return yuyuecishu;
	}
	/**
	 * 设置：违规统计
	 */
	public void setWeiguitongji(String weiguitongji) {
		this.weiguitongji = weiguitongji;
	}
	/**
	 * 获取：违规统计
	 */
	public String getWeiguitongji() {
		return weiguitongji;
	}
	/**
	 * 设置：占座统计
	 */
	public void setZhanzuotongji(String zhanzuotongji) {
		this.zhanzuotongji = zhanzuotongji;
	}
	/**
	 * 获取：占座统计
	 */
	public String getZhanzuotongji() {
		return zhanzuotongji;
	}
	/**
	 * 设置：统计日期
	 */
	public void setTongjiriqi(Date tongjiriqi) {
		this.tongjiriqi = tongjiriqi;
	}
	/**
	 * 获取：统计日期
	 */
	public Date getTongjiriqi() {
		return tongjiriqi;
	}

}
