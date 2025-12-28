package com.dao;

import com.entity.YiliaoqixieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YiliaoqixieVO;
import com.entity.view.YiliaoqixieView;


/**
 * 医疗器械
 * 
 * @author 
 * @email 
 * @date 2025-04-16 16:05:42
 */
public interface YiliaoqixieDao extends BaseMapper<YiliaoqixieEntity> {
	
	List<YiliaoqixieVO> selectListVO(@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);
	
	YiliaoqixieVO selectVO(@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);
	
	List<YiliaoqixieView> selectListView(@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);

	List<YiliaoqixieView> selectListView(Pagination page,@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);

	
	YiliaoqixieView selectView(@Param("ew") Wrapper<YiliaoqixieEntity> wrapper);
	

}
