package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FankuipingjiaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuipingjiaView;


/**
 * 反馈评价
 *
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
public interface FankuipingjiaService extends IService<FankuipingjiaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FankuipingjiaView> selectListView(Wrapper<FankuipingjiaEntity> wrapper);
   	
   	FankuipingjiaView selectView(@Param("ew") Wrapper<FankuipingjiaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FankuipingjiaEntity> wrapper);
   	
   
}

