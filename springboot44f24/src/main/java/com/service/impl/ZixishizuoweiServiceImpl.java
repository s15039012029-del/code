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


import com.dao.ZixishizuoweiDao;
import com.entity.ZixishizuoweiEntity;
import com.service.ZixishizuoweiService;
import com.entity.vo.ZixishizuoweiVO;
import com.entity.view.ZixishizuoweiView;

@Service("zixishizuoweiService")
public class ZixishizuoweiServiceImpl extends ServiceImpl<ZixishizuoweiDao, ZixishizuoweiEntity> implements ZixishizuoweiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZixishizuoweiEntity> page = this.selectPage(
                new Query<ZixishizuoweiEntity>(params).getPage(),
                new EntityWrapper<ZixishizuoweiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZixishizuoweiEntity> wrapper) {
		  Page<ZixishizuoweiView> page =new Query<ZixishizuoweiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ZixishizuoweiVO> selectListVO(Wrapper<ZixishizuoweiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZixishizuoweiVO selectVO(Wrapper<ZixishizuoweiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZixishizuoweiView> selectListView(Wrapper<ZixishizuoweiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZixishizuoweiView selectView(Wrapper<ZixishizuoweiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
