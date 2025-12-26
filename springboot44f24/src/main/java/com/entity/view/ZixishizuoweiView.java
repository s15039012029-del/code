package com.entity.view;

import com.entity.ZixishizuoweiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 自习室座位
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
@TableName("zixishizuowei")
public class ZixishizuoweiView  extends ZixishizuoweiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZixishizuoweiView(){
	}
 
 	public ZixishizuoweiView(ZixishizuoweiEntity zixishizuoweiEntity){
 	try {
			BeanUtils.copyProperties(this, zixishizuoweiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
