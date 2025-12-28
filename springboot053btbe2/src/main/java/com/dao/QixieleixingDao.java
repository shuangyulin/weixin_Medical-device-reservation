package com.dao;

import com.entity.QixieleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.QixieleixingVO;
import com.entity.view.QixieleixingView;


/**
 * 器械类型
 * 
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface QixieleixingDao extends BaseMapper<QixieleixingEntity> {
	
	List<QixieleixingVO> selectListVO(@Param("ew") Wrapper<QixieleixingEntity> wrapper);
	
	QixieleixingVO selectVO(@Param("ew") Wrapper<QixieleixingEntity> wrapper);
	
	List<QixieleixingView> selectListView(@Param("ew") Wrapper<QixieleixingEntity> wrapper);

	List<QixieleixingView> selectListView(Pagination page,@Param("ew") Wrapper<QixieleixingEntity> wrapper);

	
	QixieleixingView selectView(@Param("ew") Wrapper<QixieleixingEntity> wrapper);
	

}
