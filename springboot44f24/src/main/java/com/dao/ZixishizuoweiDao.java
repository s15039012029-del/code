package com.dao;

import com.entity.ZixishizuoweiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZixishizuoweiVO;
import com.entity.view.ZixishizuoweiView;


/**
 * 自习室座位
 * 
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public interface ZixishizuoweiDao extends BaseMapper<ZixishizuoweiEntity> {
	
	List<ZixishizuoweiVO> selectListVO(@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);
	
	ZixishizuoweiVO selectVO(@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);
	
	List<ZixishizuoweiView> selectListView(@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);

	List<ZixishizuoweiView> selectListView(Pagination page,@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);
	
	ZixishizuoweiView selectView(@Param("ew") Wrapper<ZixishizuoweiEntity> wrapper);
	

}
