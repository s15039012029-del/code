package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JishitongjiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JishitongjiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JishitongjiView;


/**
 * 计时统计
 *
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public interface JishitongjiService extends IService<JishitongjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JishitongjiVO> selectListVO(Wrapper<JishitongjiEntity> wrapper);
   	
   	JishitongjiVO selectVO(@Param("ew") Wrapper<JishitongjiEntity> wrapper);
   	
   	List<JishitongjiView> selectListView(Wrapper<JishitongjiEntity> wrapper);
   	
   	JishitongjiView selectView(@Param("ew") Wrapper<JishitongjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JishitongjiEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<JishitongjiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<JishitongjiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<JishitongjiEntity> wrapper);



}

