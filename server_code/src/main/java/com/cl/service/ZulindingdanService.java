package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZulindingdanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZulindingdanView;


/**
 * 租赁订单
 *
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface ZulindingdanService extends IService<ZulindingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZulindingdanView> selectListView(Wrapper<ZulindingdanEntity> wrapper);
   	
   	ZulindingdanView selectView(@Param("ew") Wrapper<ZulindingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZulindingdanEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ZulindingdanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ZulindingdanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ZulindingdanEntity> wrapper);



}

