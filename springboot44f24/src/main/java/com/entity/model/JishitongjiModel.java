package com.entity.model;

import com.entity.JishitongjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 计时统计
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public class JishitongjiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date tongjiriqi;
				
	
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
