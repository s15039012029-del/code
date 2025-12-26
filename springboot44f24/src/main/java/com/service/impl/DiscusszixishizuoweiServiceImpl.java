package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DiscusszixishizuoweiDao;
import com.entity.DiscusszixishizuoweiEntity;
import com.service.DiscusszixishizuoweiService;
import com.entity.vo.DiscusszixishizuoweiVO;
import com.entity.view.DiscusszixishizuoweiView;

@Service("discusszixishizuoweiService")
public class DiscusszixishizuoweiServiceImpl extends ServiceImpl<DiscusszixishizuoweiDao, DiscusszixishizuoweiEntity> implements DiscusszixishizuoweiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusszixishizuoweiEntity> page = this.selectPage(
                new Query<DiscusszixishizuoweiEntity>(params).getPage(),
                new EntityWrapper<DiscusszixishizuoweiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusszixishizuoweiEntity> wrapper) {
		  Page<DiscusszixishizuoweiView> page =new Query<DiscusszixishizuoweiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<DiscusszixishizuoweiVO> selectListVO(Wrapper<DiscusszixishizuoweiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusszixishizuoweiVO selectVO(Wrapper<DiscusszixishizuoweiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusszixishizuoweiView> selectListView(Wrapper<DiscusszixishizuoweiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusszixishizuoweiView selectView(Wrapper<DiscusszixishizuoweiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
