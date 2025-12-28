package com.dao;

import com.entity.DiscussyiliaoqixieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussyiliaoqixieVO;
import com.entity.view.DiscussyiliaoqixieView;


/**
 * 医疗器械评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-16 16:05:43
 */
public interface DiscussyiliaoqixieDao extends BaseMapper<DiscussyiliaoqixieEntity> {
	
	List<DiscussyiliaoqixieVO> selectListVO(@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);
	
	DiscussyiliaoqixieVO selectVO(@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);
	
	List<DiscussyiliaoqixieView> selectListView(@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);

	List<DiscussyiliaoqixieView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);

	
	DiscussyiliaoqixieView selectView(@Param("ew") Wrapper<DiscussyiliaoqixieEntity> wrapper);
	

}
