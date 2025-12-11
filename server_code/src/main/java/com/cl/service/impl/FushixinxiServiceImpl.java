package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.FushixinxiDao;
import com.cl.entity.FushixinxiEntity;
import com.cl.service.FushixinxiService;
import com.cl.entity.view.FushixinxiView;

@Service("fushixinxiService")
public class FushixinxiServiceImpl extends ServiceImpl<FushixinxiDao, FushixinxiEntity> implements FushixinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FushixinxiEntity> page = this.selectPage(
                new Query<FushixinxiEntity>(params).getPage(),
                new EntityWrapper<FushixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FushixinxiEntity> wrapper) {
		  Page<FushixinxiView> page =new Query<FushixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<FushixinxiView> selectListView(Wrapper<FushixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FushixinxiView selectView(Wrapper<FushixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<FushixinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<FushixinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<FushixinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
