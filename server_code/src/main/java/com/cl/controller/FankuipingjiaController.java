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

import com.cl.entity.FankuipingjiaEntity;
import com.cl.entity.view.FankuipingjiaView;

import com.cl.service.FankuipingjiaService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 反馈评价
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
@RestController
@RequestMapping("/fankuipingjia")
public class FankuipingjiaController {
    @Autowired
    private FankuipingjiaService fankuipingjiaService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FankuipingjiaEntity fankuipingjia,
                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                        if(tableName.equals("yonghu")) {
                    fankuipingjia.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                            EntityWrapper<FankuipingjiaEntity> ew = new EntityWrapper<FankuipingjiaEntity>();
                                                                                                                                                                                
        
        
        PageUtils page = fankuipingjiaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fankuipingjia), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,FankuipingjiaEntity fankuipingjia,
		HttpServletRequest request){
        EntityWrapper<FankuipingjiaEntity> ew = new EntityWrapper<FankuipingjiaEntity>();

		PageUtils page = fankuipingjiaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fankuipingjia), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FankuipingjiaEntity fankuipingjia){
       	EntityWrapper<FankuipingjiaEntity> ew = new EntityWrapper<FankuipingjiaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fankuipingjia, "fankuipingjia")); 
        return R.ok().put("data", fankuipingjiaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FankuipingjiaEntity fankuipingjia){
        EntityWrapper< FankuipingjiaEntity> ew = new EntityWrapper< FankuipingjiaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fankuipingjia, "fankuipingjia")); 
		FankuipingjiaView fankuipingjiaView =  fankuipingjiaService.selectView(ew);
		return R.ok("查询反馈评价成功").put("data", fankuipingjiaView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FankuipingjiaEntity fankuipingjia = fankuipingjiaService.selectById(id);
		fankuipingjia = fankuipingjiaService.selectView(new EntityWrapper<FankuipingjiaEntity>().eq("id", id));
        return R.ok().put("data", fankuipingjia);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FankuipingjiaEntity fankuipingjia = fankuipingjiaService.selectById(id);
		fankuipingjia = fankuipingjiaService.selectView(new EntityWrapper<FankuipingjiaEntity>().eq("id", id));
        return R.ok().put("data", fankuipingjia);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增反馈评价")
    public R save(@RequestBody FankuipingjiaEntity fankuipingjia, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fankuipingjia);
        fankuipingjiaService.insert(fankuipingjia);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增反馈评价")
    @RequestMapping("/add")
    public R add(@RequestBody FankuipingjiaEntity fankuipingjia, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fankuipingjia);
        fankuipingjiaService.insert(fankuipingjia);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改反馈评价")
    public R update(@RequestBody FankuipingjiaEntity fankuipingjia, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fankuipingjia);
        fankuipingjiaService.updateById(fankuipingjia);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除反馈评价")
    public R delete(@RequestBody Long[] ids){
        fankuipingjiaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
