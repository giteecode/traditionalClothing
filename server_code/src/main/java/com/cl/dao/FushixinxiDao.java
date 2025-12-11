package com.cl.dao;

import com.cl.entity.FushixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FushixinxiView;


/**
 * 服饰信息
 * 
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface FushixinxiDao extends BaseMapper<FushixinxiEntity> {
	
	List<FushixinxiView> selectListView(@Param("ew") Wrapper<FushixinxiEntity> wrapper);

	List<FushixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<FushixinxiEntity> wrapper);
	
	FushixinxiView selectView(@Param("ew") Wrapper<FushixinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FushixinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FushixinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FushixinxiEntity> wrapper);



}
