package com.dao;

import com.entity.DiscusszixishizuoweiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusszixishizuoweiVO;
import com.entity.view.DiscusszixishizuoweiView;


/**
 * 自习室座位评论表
 * 
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public interface DiscusszixishizuoweiDao extends BaseMapper<DiscusszixishizuoweiEntity> {
	
	List<DiscusszixishizuoweiVO> selectListVO(@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);
	
	DiscusszixishizuoweiVO selectVO(@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);
	
	List<DiscusszixishizuoweiView> selectListView(@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);

	List<DiscusszixishizuoweiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);
	
	DiscusszixishizuoweiView selectView(@Param("ew") Wrapper<DiscusszixishizuoweiEntity> wrapper);
	

}
