package com.dao;

import com.entity.JishitongjiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JishitongjiVO;
import com.entity.view.JishitongjiView;


/**
 * 计时统计
 * 
 * @author 
 * @email 
 * @date 2023-02-01 16:57:40
 */
public interface JishitongjiDao extends BaseMapper<JishitongjiEntity> {
	
	List<JishitongjiVO> selectListVO(@Param("ew") Wrapper<JishitongjiEntity> wrapper);
	
	JishitongjiVO selectVO(@Param("ew") Wrapper<JishitongjiEntity> wrapper);
	
	List<JishitongjiView> selectListView(@Param("ew") Wrapper<JishitongjiEntity> wrapper);

	List<JishitongjiView> selectListView(Pagination page,@Param("ew") Wrapper<JishitongjiEntity> wrapper);
	
	JishitongjiView selectView(@Param("ew") Wrapper<JishitongjiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JishitongjiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JishitongjiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JishitongjiEntity> wrapper);



}
