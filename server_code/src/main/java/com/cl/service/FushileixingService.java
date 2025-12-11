package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FushileixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FushileixingView;


/**
 * 服饰类型
 *
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface FushileixingService extends IService<FushileixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FushileixingView> selectListView(Wrapper<FushileixingEntity> wrapper);
   	
   	FushileixingView selectView(@Param("ew") Wrapper<FushileixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FushileixingEntity> wrapper);
   	
   
}

