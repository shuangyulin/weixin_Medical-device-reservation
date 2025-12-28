package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.GuihaixiaoduEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.GuihaixiaoduVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.GuihaixiaoduView;


/**
 * 归还消毒
 *
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface GuihaixiaoduService extends IService<GuihaixiaoduEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GuihaixiaoduVO> selectListVO(Wrapper<GuihaixiaoduEntity> wrapper);
   	
   	GuihaixiaoduVO selectVO(@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);
   	
   	List<GuihaixiaoduView> selectListView(Wrapper<GuihaixiaoduEntity> wrapper);
   	
   	GuihaixiaoduView selectView(@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GuihaixiaoduEntity> wrapper);

   	

}

