package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussfushixinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussfushixinxiView;


/**
 * 服饰信息评论表
 *
 * @author 
 * @email 
 * @date 2025-03-12 22:40:31
 */
public interface DiscussfushixinxiService extends IService<DiscussfushixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussfushixinxiView> selectListView(Wrapper<DiscussfushixinxiEntity> wrapper);
   	
   	DiscussfushixinxiView selectView(@Param("ew") Wrapper<DiscussfushixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussfushixinxiEntity> wrapper);
   	
   
}

