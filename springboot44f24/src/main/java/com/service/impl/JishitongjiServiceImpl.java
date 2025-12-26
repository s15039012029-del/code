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


import com.dao.JishitongjiDao;
import com.entity.JishitongjiEntity;
import com.service.JishitongjiService;
import com.entity.vo.JishitongjiVO;
import com.entity.view.JishitongjiView;

@Service("jishitongjiService")
public class JishitongjiServiceImpl extends ServiceImpl<JishitongjiDao, JishitongjiEntity> implements JishitongjiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JishitongjiEntity> page = this.selectPage(
                new Query<JishitongjiEntity>(params).getPage(),
                new EntityWrapper<JishitongjiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JishitongjiEntity> wrapper) {
		  Page<JishitongjiView> page =new Query<JishitongjiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<JishitongjiVO> selectListVO(Wrapper<JishitongjiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JishitongjiVO selectVO(Wrapper<JishitongjiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JishitongjiView> selectListView(Wrapper<JishitongjiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JishitongjiView selectView(Wrapper<JishitongjiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<JishitongjiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<JishitongjiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<JishitongjiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
