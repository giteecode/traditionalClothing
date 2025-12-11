package com.cl.dao;

import com.cl.entity.FankuipingjiaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuipingjiaView;


/**
 * 反馈评价
 * 
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface FankuipingjiaDao extends BaseMapper<FankuipingjiaEntity> {
	
	List<FankuipingjiaView> selectListView(@Param("ew") Wrapper<FankuipingjiaEntity> wrapper);

	List<FankuipingjiaView> selectListView(Pagination page,@Param("ew") Wrapper<FankuipingjiaEntity> wrapper);
	
	FankuipingjiaView selectView(@Param("ew") Wrapper<FankuipingjiaEntity> wrapper);


}
