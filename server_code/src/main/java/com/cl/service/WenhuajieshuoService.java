package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WenhuajieshuoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WenhuajieshuoView;


/**
 * 文化解说
 *
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface WenhuajieshuoService extends IService<WenhuajieshuoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WenhuajieshuoView> selectListView(Wrapper<WenhuajieshuoEntity> wrapper);
   	
   	WenhuajieshuoView selectView(@Param("ew") Wrapper<WenhuajieshuoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WenhuajieshuoEntity> wrapper);
   	
   
}

