package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussyiliaoqixieEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussyiliaoqixieVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussyiliaoqixieView;


/**
 * 医疗器械评论表
 *
 * @author 
 * @email 
 * @date 2025-04-16 16:05:43
 */
public interface DiscussyiliaoqixieService extends IService<DiscussyiliaoqixieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyiliaoqixieVO> selectListVO(Wrapper<DiscussyiliaoqixieEntity> wrapper);
   	
   	DiscussyiliaoqixieVO selectVO(@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);
   	
   	List<DiscussyiliaoqixieView> selectListView(Wrapper<DiscussyiliaoqixieEntity> wrapper);
   	
   	DiscussyiliaoqixieView selectView(@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyiliaoqixieEntity> wrapper);

   	

}

