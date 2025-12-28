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

import com.entity.QixieleixingEntity;
import com.entity.view.QixieleixingView;

import com.service.QixieleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 器械类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
@RestController
@RequestMapping("/qixieleixing")
public class QixieleixingController {
    @Autowired
    private QixieleixingService qixieleixingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,QixieleixingEntity qixieleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QixieleixingEntity> ew = new EntityWrapper<QixieleixingEntity>();


        //查询结果
		PageUtils page = qixieleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qixieleixing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,QixieleixingEntity qixieleixing, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<QixieleixingEntity> ew = new EntityWrapper<QixieleixingEntity>();

        //查询结果
		PageUtils page = qixieleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, qixieleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( QixieleixingEntity qixieleixing){
       	EntityWrapper<QixieleixingEntity> ew = new EntityWrapper<QixieleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( qixieleixing, "qixieleixing")); 
        return R.ok().put("data", qixieleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(QixieleixingEntity qixieleixing){
        EntityWrapper< QixieleixingEntity> ew = new EntityWrapper< QixieleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( qixieleixing, "qixieleixing")); 
		QixieleixingView qixieleixingView =  qixieleixingService.selectView(ew);
		return R.ok("查询器械类型成功").put("data", qixieleixingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        QixieleixingEntity qixieleixing = qixieleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qixieleixing,deSens);
        return R.ok().put("data", qixieleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        QixieleixingEntity qixieleixing = qixieleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(qixieleixing,deSens);
        return R.ok().put("data", qixieleixing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增器械类型") 
    public R save(@RequestBody QixieleixingEntity qixieleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(qixieleixingService.selectCount(new EntityWrapper<QixieleixingEntity>().eq("qixieleixing", qixieleixing.getQixieleixing()))>0) {
            return R.error("器械类型已存在");
        }
        //ValidatorUtils.validateEntity(qixieleixing);
        qixieleixingService.insert(qixieleixing);
        return R.ok().put("data",qixieleixing.getId());
    }
    
    /**
     * 前台保存
     */
    @SysLog("新增器械类型")
    @RequestMapping("/add")
    public R add(@RequestBody QixieleixingEntity qixieleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(qixieleixingService.selectCount(new EntityWrapper<QixieleixingEntity>().eq("qixieleixing", qixieleixing.getQixieleixing()))>0) {
            return R.error("器械类型已存在");
        }
        //ValidatorUtils.validateEntity(qixieleixing);
        qixieleixingService.insert(qixieleixing);
        return R.ok().put("data",qixieleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改器械类型")
    public R update(@RequestBody QixieleixingEntity qixieleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(qixieleixing);
        //验证字段唯一性，否则返回错误信息
        if(qixieleixingService.selectCount(new EntityWrapper<QixieleixingEntity>().ne("id", qixieleixing.getId()).eq("qixieleixing", qixieleixing.getQixieleixing()))>0) {
            return R.error("器械类型已存在");
        }
        //全部更新
        qixieleixingService.updateById(qixieleixing);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除器械类型")
    public R delete(@RequestBody Long[] ids){
        qixieleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
