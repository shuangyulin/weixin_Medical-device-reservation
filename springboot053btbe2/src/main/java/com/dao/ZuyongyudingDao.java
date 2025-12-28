package com.dao;

import com.entity.ZuyongyudingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZuyongyudingVO;
import com.entity.view.ZuyongyudingView;


/**
 * 租用预订
 * 
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface ZuyongyudingDao extends BaseMapper<ZuyongyudingEntity> {
	
	List<ZuyongyudingVO> selectListVO(@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);
	
	ZuyongyudingVO selectVO(@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);
	
	List<ZuyongyudingView> selectListView(@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);

	List<ZuyongyudingView> selectListView(Pagination page,@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);

	
	ZuyongyudingView selectView(@Param("ew") Wrapper<ZuyongyudingEntity> wrapper);
	

}
