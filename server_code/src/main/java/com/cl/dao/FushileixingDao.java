package com.cl.dao;

import com.cl.entity.FushileixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FushileixingView;


/**
 * 服饰类型
 * 
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface FushileixingDao extends BaseMapper<FushileixingEntity> {
	
	List<FushileixingView> selectListView(@Param("ew") Wrapper<FushileixingEntity> wrapper);

	List<FushileixingView> selectListView(Pagination page,@Param("ew") Wrapper<FushileixingEntity> wrapper);
	
	FushileixingView selectView(@Param("ew") Wrapper<FushileixingEntity> wrapper);


}
