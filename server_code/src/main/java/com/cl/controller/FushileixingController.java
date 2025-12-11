package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.FushileixingEntity;
import com.cl.entity.view.FushileixingView;

import com.cl.service.FushileixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 服饰类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
@RestController
@RequestMapping("/fushileixing")
public class FushileixingController {
    @Autowired
    private FushileixingService fushileixingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FushileixingEntity fushileixing,
                                            HttpServletRequest request){
                                    EntityWrapper<FushileixingEntity> ew = new EntityWrapper<FushileixingEntity>();
                                                        
        
        
        PageUtils page = fushileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fushileixing), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,FushileixingEntity fushileixing,
		HttpServletRequest request){
        EntityWrapper<FushileixingEntity> ew = new EntityWrapper<FushileixingEntity>();

		PageUtils page = fushileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fushileixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FushileixingEntity fushileixing){
       	EntityWrapper<FushileixingEntity> ew = new EntityWrapper<FushileixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fushileixing, "fushileixing")); 
        return R.ok().put("data", fushileixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FushileixingEntity fushileixing){
        EntityWrapper< FushileixingEntity> ew = new EntityWrapper< FushileixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fushileixing, "fushileixing")); 
		FushileixingView fushileixingView =  fushileixingService.selectView(ew);
		return R.ok("查询服饰类型成功").put("data", fushileixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FushileixingEntity fushileixing = fushileixingService.selectById(id);
		fushileixing = fushileixingService.selectView(new EntityWrapper<FushileixingEntity>().eq("id", id));
        return R.ok().put("data", fushileixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FushileixingEntity fushileixing = fushileixingService.selectById(id);
		fushileixing = fushileixingService.selectView(new EntityWrapper<FushileixingEntity>().eq("id", id));
        return R.ok().put("data", fushileixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增服饰类型")
    public R save(@RequestBody FushileixingEntity fushileixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fushileixing);
        fushileixingService.insert(fushileixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增服饰类型")
    @RequestMapping("/add")
    public R add(@RequestBody FushileixingEntity fushileixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fushileixing);
        fushileixingService.insert(fushileixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改服饰类型")
    public R update(@RequestBody FushileixingEntity fushileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fushileixing);
        fushileixingService.updateById(fushileixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除服饰类型")
    public R delete(@RequestBody Long[] ids){
        fushileixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
