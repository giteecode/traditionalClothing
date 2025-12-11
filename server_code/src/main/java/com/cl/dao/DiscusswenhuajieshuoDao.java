package com.cl.dao;

import com.cl.entity.DiscusswenhuajieshuoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusswenhuajieshuoView;


/**
 * 文化解说评论表
 * 
 * @author 
 * @email 
 * @date 2025-03-12 22:40:31
 */
public interface DiscusswenhuajieshuoDao extends BaseMapper<DiscusswenhuajieshuoEntity> {
	
	List<DiscusswenhuajieshuoView> selectListView(@Param("ew") Wrapper<DiscusswenhuajieshuoEntity> wrapper);

	List<DiscusswenhuajieshuoView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusswenhuajieshuoEntity> wrapper);
	
	DiscusswenhuajieshuoView selectView(@Param("ew") Wrapper<DiscusswenhuajieshuoEntity> wrapper);


}
