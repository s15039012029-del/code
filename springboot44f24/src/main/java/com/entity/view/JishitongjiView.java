package com.entity.view;

import com.entity.JishitongjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 计时统计
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
@TableName("jishitongji")
public class JishitongjiView  extends JishitongjiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JishitongjiView(){
	}
 
 	public JishitongjiView(JishitongjiEntity jishitongjiEntity){
 	try {
			BeanUtils.copyProperties(this, jishitongjiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
