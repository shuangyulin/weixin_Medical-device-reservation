package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YiliaoqixieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YiliaoqixieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YiliaoqixieView;


/**
 * 医疗器械
 *
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface YiliaoqixieService extends IService<YiliaoqixieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YiliaoqixieVO> selectListVO(Wrapper<YiliaoqixieEntity> wrapper);
   	
   	YiliaoqixieVO selectVO(@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);
   	
   	List<YiliaoqixieView> selectListView(Wrapper<YiliaoqixieEntity> wrapper);
   	
   	YiliaoqixieView selectView(@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YiliaoqixieEntity> wrapper);

   	

}

