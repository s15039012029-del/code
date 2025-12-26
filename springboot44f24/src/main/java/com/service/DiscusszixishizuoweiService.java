package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusszixishizuoweiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusszixishizuoweiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusszixishizuoweiView;


/**
 * 自习室座位评论表
 *
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public interface DiscusszixishizuoweiService extends IService<DiscusszixishizuoweiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusszixishizuoweiVO> selectListVO(Wrapper<DiscusszixishizuoweiEntity> wrapper);
   	
   	DiscusszixishizuoweiVO selectVO(@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);
   	
   	List<DiscusszixishizuoweiView> selectListView(Wrapper<DiscusszixishizuoweiEntity> wrapper);
   	
   	DiscusszixishizuoweiView selectView(@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusszixishizuoweiEntity> wrapper);
   	

}

