package com.cl.dao;

import com.cl.entity.DiscussfushixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussfushixinxiView;


/**
 * 服饰信息评论表
 * 
 * @author 
 * @email 
 * @date 2025-03-12 22:40:31
 */
public interface DiscussfushixinxiDao extends BaseMapper<DiscussfushixinxiEntity> {
	
	List<DiscussfushixinxiView> selectListView(@Param("ew") Wrapper<DiscussfushixinxiEntity> wrapper);

	List<DiscussfushixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussfushixinxiEntity> wrapper);
	
	DiscussfushixinxiView selectView(@Param("ew") Wrapper<DiscussfushixinxiEntity> wrapper);


}
