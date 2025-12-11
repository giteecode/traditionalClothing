package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscusswenhuajieshuoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusswenhuajieshuoView;


/**
 * 文化解说评论表
 *
 * @author 
 * @email 
 * @date 2025-03-12 22:40:31
 */
public interface DiscusswenhuajieshuoService extends IService<DiscusswenhuajieshuoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusswenhuajieshuoView> selectListView(Wrapper<DiscusswenhuajieshuoEntity> wrapper);
   	
   	DiscusswenhuajieshuoView selectView(@Param("ew") Wrapper<DiscusswenhuajieshuoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusswenhuajieshuoEntity> wrapper);
   	
   
}

