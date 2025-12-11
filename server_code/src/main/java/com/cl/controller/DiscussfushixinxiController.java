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

import com.cl.entity.DiscussfushixinxiEntity;
import com.cl.entity.view.DiscussfushixinxiView;

import com.cl.service.DiscussfushixinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 服饰信息评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-12 22:40:31
 */
@RestController
@RequestMapping("/discussfushixinxi")
public class DiscussfushixinxiController {
    @Autowired
    private DiscussfushixinxiService discussfushixinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussfushixinxiEntity discussfushixinxi,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<DiscussfushixinxiEntity> ew = new EntityWrapper<DiscussfushixinxiEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = discussfushixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussfushixinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussfushixinxiEntity discussfushixinxi,
		HttpServletRequest request){
        EntityWrapper<DiscussfushixinxiEntity> ew = new EntityWrapper<DiscussfushixinxiEntity>();

		PageUtils page = discussfushixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussfushixinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussfushixinxiEntity discussfushixinxi){
       	EntityWrapper<DiscussfushixinxiEntity> ew = new EntityWrapper<DiscussfushixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussfushixinxi, "discussfushixinxi")); 
        return R.ok().put("data", discussfushixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussfushixinxiEntity discussfushixinxi){
        EntityWrapper< DiscussfushixinxiEntity> ew = new EntityWrapper< DiscussfushixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussfushixinxi, "discussfushixinxi")); 
		DiscussfushixinxiView discussfushixinxiView =  discussfushixinxiService.selectView(ew);
		return R.ok("查询服饰信息评论表成功").put("data", discussfushixinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussfushixinxiEntity discussfushixinxi = discussfushixinxiService.selectById(id);
		discussfushixinxi = discussfushixinxiService.selectView(new EntityWrapper<DiscussfushixinxiEntity>().eq("id", id));
        return R.ok().put("data", discussfushixinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussfushixinxiEntity discussfushixinxi = discussfushixinxiService.selectById(id);
		discussfushixinxi = discussfushixinxiService.selectView(new EntityWrapper<DiscussfushixinxiEntity>().eq("id", id));
        return R.ok().put("data", discussfushixinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增服饰信息评论表")
    public R save(@RequestBody DiscussfushixinxiEntity discussfushixinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussfushixinxi);
        discussfushixinxiService.insert(discussfushixinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增服饰信息评论表")
    @RequestMapping("/add")
    public R add(@RequestBody DiscussfushixinxiEntity discussfushixinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussfushixinxi);
        discussfushixinxiService.insert(discussfushixinxi);
        return R.ok();
    }

     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussfushixinxiEntity discussfushixinxi = discussfushixinxiService.selectOne(new EntityWrapper<DiscussfushixinxiEntity>().eq("", username));
        return R.ok().put("data", discussfushixinxi);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussfushixinxiEntity discussfushixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussfushixinxi);
        discussfushixinxiService.updateById(discussfushixinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除服饰信息评论表")
    public R delete(@RequestBody Long[] ids){
        discussfushixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussfushixinxiEntity discussfushixinxi, HttpServletRequest request,String pre){
        EntityWrapper<DiscussfushixinxiEntity> ew = new EntityWrapper<DiscussfushixinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discussfushixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussfushixinxi), params), params));
        return R.ok().put("data", page);
    }









}
