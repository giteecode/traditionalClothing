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

import com.cl.entity.WenhuajieshuoEntity;
import com.cl.entity.view.WenhuajieshuoView;

import com.cl.service.WenhuajieshuoService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 文化解说
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-12 22:40:30
 */
@RestController
@RequestMapping("/wenhuajieshuo")
public class WenhuajieshuoController {
    @Autowired
    private WenhuajieshuoService wenhuajieshuoService;

    @Autowired
    private StoreupService storeupService;








    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WenhuajieshuoEntity wenhuajieshuo,
                                                                                                                            @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianStart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianEnd,
                                                                                HttpServletRequest request){
                                    EntityWrapper<WenhuajieshuoEntity> ew = new EntityWrapper<WenhuajieshuoEntity>();
                                                                                                                                                                                        if(fabushijianStart!=null) ew.ge("fabushijian", fabushijianStart);
                    if(fabushijianEnd!=null) ew.le("fabushijian", fabushijianEnd);
                                                                                                                    
        
        
        PageUtils page = wenhuajieshuoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wenhuajieshuo), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WenhuajieshuoEntity wenhuajieshuo,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianStart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianEnd,
		HttpServletRequest request){
        EntityWrapper<WenhuajieshuoEntity> ew = new EntityWrapper<WenhuajieshuoEntity>();
                if(fabushijianStart!=null) ew.ge("fabushijian", fabushijianStart);
                if(fabushijianEnd!=null) ew.le("fabushijian", fabushijianEnd);

		PageUtils page = wenhuajieshuoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wenhuajieshuo), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WenhuajieshuoEntity wenhuajieshuo){
       	EntityWrapper<WenhuajieshuoEntity> ew = new EntityWrapper<WenhuajieshuoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wenhuajieshuo, "wenhuajieshuo")); 
        return R.ok().put("data", wenhuajieshuoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WenhuajieshuoEntity wenhuajieshuo){
        EntityWrapper< WenhuajieshuoEntity> ew = new EntityWrapper< WenhuajieshuoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wenhuajieshuo, "wenhuajieshuo")); 
		WenhuajieshuoView wenhuajieshuoView =  wenhuajieshuoService.selectView(ew);
		return R.ok("查询文化解说成功").put("data", wenhuajieshuoView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WenhuajieshuoEntity wenhuajieshuo = wenhuajieshuoService.selectById(id);
		wenhuajieshuo = wenhuajieshuoService.selectView(new EntityWrapper<WenhuajieshuoEntity>().eq("id", id));
        return R.ok().put("data", wenhuajieshuo);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WenhuajieshuoEntity wenhuajieshuo = wenhuajieshuoService.selectById(id);
		wenhuajieshuo = wenhuajieshuoService.selectView(new EntityWrapper<WenhuajieshuoEntity>().eq("id", id));
        return R.ok().put("data", wenhuajieshuo);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        WenhuajieshuoEntity wenhuajieshuo = wenhuajieshuoService.selectById(id);
        if(type.equals("1")) {
        	wenhuajieshuo.setThumbsupNumber(wenhuajieshuo.getThumbsupNumber()+1);
        } else {
        	wenhuajieshuo.setCrazilyNumber(wenhuajieshuo.getCrazilyNumber()+1);
        }
        wenhuajieshuoService.updateById(wenhuajieshuo);
        return R.ok("投票成功");
    }

    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增文化解说")
    public R save(@RequestBody WenhuajieshuoEntity wenhuajieshuo, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wenhuajieshuo);
        wenhuajieshuoService.insert(wenhuajieshuo);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增文化解说")
    @RequestMapping("/add")
    public R add(@RequestBody WenhuajieshuoEntity wenhuajieshuo, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(wenhuajieshuo);
        wenhuajieshuoService.insert(wenhuajieshuo);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改文化解说")
    public R update(@RequestBody WenhuajieshuoEntity wenhuajieshuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wenhuajieshuo);
        wenhuajieshuoService.updateById(wenhuajieshuo);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除文化解说")
    public R delete(@RequestBody Long[] ids){
        wenhuajieshuoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
