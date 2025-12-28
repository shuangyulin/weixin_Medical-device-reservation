package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZuyongyudingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZuyongyudingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZuyongyudingView;


/**
 * 租用预订
 *
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface ZuyongyudingService extends IService<ZuyongyudingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZuyongyudingVO> selectListVO(Wrapper<ZuyongyudingEntity> wrapper);
   	
   	ZuyongyudingVO selectVO(@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);
   	
   	List<ZuyongyudingView> selectListView(Wrapper<ZuyongyudingEntity> wrapper);
   	
   	ZuyongyudingView selectView(@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZuyongyudingEntity> wrapper);

   	

}

