package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZixishizuoweiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZixishizuoweiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZixishizuoweiView;


/**
 * 自习室座位
 *
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public interface ZixishizuoweiService extends IService<ZixishizuoweiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZixishizuoweiVO> selectListVO(Wrapper<ZixishizuoweiEntity> wrapper);
   	
   	ZixishizuoweiVO selectVO(@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);
   	
   	List<ZixishizuoweiView> selectListView(Wrapper<ZixishizuoweiEntity> wrapper);
   	
   	ZixishizuoweiView selectView(@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZixishizuoweiEntity> wrapper);
   	

}

