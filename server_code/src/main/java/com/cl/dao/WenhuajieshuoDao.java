package com.cl.dao;

import com.cl.entity.WenhuajieshuoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WenhuajieshuoView;


/**
 * 文化解说
 * 
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface WenhuajieshuoDao extends BaseMapper<WenhuajieshuoEntity> {
	
	List<WenhuajieshuoView> selectListView(@Param("ew") Wrapper<WenhuajieshuoEntity> wrapper);

	List<WenhuajieshuoView> selectListView(Pagination page,@Param("ew") Wrapper<WenhuajieshuoEntity> wrapper);
	
	WenhuajieshuoView selectView(@Param("ew") Wrapper<WenhuajieshuoEntity> wrapper);


}
