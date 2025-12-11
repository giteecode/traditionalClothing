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


import com.cl.dao.WenhuajieshuoDao;
import com.cl.entity.WenhuajieshuoEntity;
import com.cl.service.WenhuajieshuoService;
import com.cl.entity.view.WenhuajieshuoView;

@Service("wenhuajieshuoService")
public class WenhuajieshuoServiceImpl extends ServiceImpl<WenhuajieshuoDao, WenhuajieshuoEntity> implements WenhuajieshuoService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WenhuajieshuoEntity> page = this.selectPage(
                new Query<WenhuajieshuoEntity>(params).getPage(),
                new EntityWrapper<WenhuajieshuoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<WenhuajieshuoEntity> wrapper) {
		  Page<WenhuajieshuoView> page =new Query<WenhuajieshuoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<WenhuajieshuoView> selectListView(Wrapper<WenhuajieshuoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WenhuajieshuoView selectView(Wrapper<WenhuajieshuoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
