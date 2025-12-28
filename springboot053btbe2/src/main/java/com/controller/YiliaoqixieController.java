package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.YiliaoqixieEntity;
import com.entity.view.YiliaoqixieView;

import com.service.YiliaoqixieService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 医疗器械
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
@RestController
@RequestMapping("/yiliaoqixie")
public class YiliaoqixieController {
    @Autowired
    private YiliaoqixieService yiliaoqixieService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YiliaoqixieEntity yiliaoqixie,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YiliaoqixieEntity> ew = new EntityWrapper<YiliaoqixieEntity>();


        //查询结果
		PageUtils page = yiliaoqixieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiliaoqixie), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YiliaoqixieEntity yiliaoqixie, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<YiliaoqixieEntity> ew = new EntityWrapper<YiliaoqixieEntity>();

        //查询结果
		PageUtils page = yiliaoqixieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yiliaoqixie), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YiliaoqixieEntity yiliaoqixie){
       	EntityWrapper<YiliaoqixieEntity> ew = new EntityWrapper<YiliaoqixieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yiliaoqixie, "yiliaoqixie")); 
        return R.ok().put("data", yiliaoqixieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YiliaoqixieEntity yiliaoqixie){
        EntityWrapper< YiliaoqixieEntity> ew = new EntityWrapper< YiliaoqixieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yiliaoqixie, "yiliaoqixie")); 
		YiliaoqixieView yiliaoqixieView =  yiliaoqixieService.selectView(ew);
		return R.ok("查询医疗器械成功").put("data", yiliaoqixieView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YiliaoqixieEntity yiliaoqixie = yiliaoqixieService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yiliaoqixie,deSens);
        return R.ok().put("data", yiliaoqixie);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YiliaoqixieEntity yiliaoqixie = yiliaoqixieService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(yiliaoqixie,deSens);
        return R.ok().put("data", yiliaoqixie);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增医疗器械") 
    public R save(@RequestBody YiliaoqixieEntity yiliaoqixie, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(yiliaoqixieService.selectCount(new EntityWrapper<YiliaoqixieEntity>().eq("qixiebianhao", yiliaoqixie.getQixiebianhao()))>0) {
            return R.error("器械编号已存在");
        }
        //ValidatorUtils.validateEntity(yiliaoqixie);
        yiliaoqixieService.insert(yiliaoqixie);
        return R.ok().put("data",yiliaoqixie.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增医疗器械")
    @RequestMapping("/add")
    public R add(@RequestBody YiliaoqixieEntity yiliaoqixie, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(yiliaoqixieService.selectCount(new EntityWrapper<YiliaoqixieEntity>().eq("qixiebianhao", yiliaoqixie.getQixiebianhao()))>0) {
            return R.error("器械编号已存在");
        }
        //ValidatorUtils.validateEntity(yiliaoqixie);
        yiliaoqixieService.insert(yiliaoqixie);
        return R.ok().put("data",yiliaoqixie.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改医疗器械")
    public R update(@RequestBody YiliaoqixieEntity yiliaoqixie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yiliaoqixie);
        //验证字段唯一性，否则返回错误信息
        if(yiliaoqixieService.selectCount(new EntityWrapper<YiliaoqixieEntity>().ne("id", yiliaoqixie.getId()).eq("qixiebianhao", yiliaoqixie.getQixiebianhao()))>0) {
            return R.error("器械编号已存在");
        }
        //全部更新
        yiliaoqixieService.updateById(yiliaoqixie);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除医疗器械")
    public R delete(@RequestBody Long[] ids){
        yiliaoqixieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
