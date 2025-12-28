package com.dao;

import com.entity.GuihaixiaoduEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.GuihaixiaoduVO;
import com.entity.view.GuihaixiaoduView;


/**
 * 归还消毒
 * 
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface GuihaixiaoduDao extends BaseMapper<GuihaixiaoduEntity> {
	
	List<GuihaixiaoduVO> selectListVO(@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);
	
	GuihaixiaoduVO selectVO(@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);
	
	List<GuihaixiaoduView> selectListView(@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);

	List<GuihaixiaoduView> selectListView(Pagination page,@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);

	
	GuihaixiaoduView selectView(@Param("ew") Wrapper<GuihaixiaoduEntity> wrapper);
	

}
