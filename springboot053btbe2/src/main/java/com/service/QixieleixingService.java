package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QixieleixingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.QixieleixingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QixieleixingView;


/**
 * 器械类型
 *
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface QixieleixingService extends IService<QixieleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QixieleixingVO> selectListVO(Wrapper<QixieleixingEntity> wrapper);
   	
   	QixieleixingVO selectVO(@Param("ew") Wrapper<QixieleixingEntity> wrapper);
   	
   	List<QixieleixingView> selectListView(Wrapper<QixieleixingEntity> wrapper);
   	
   	QixieleixingView selectView(@Param("ew") Wrapper<QixieleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QixieleixingEntity> wrapper);

   	

}

