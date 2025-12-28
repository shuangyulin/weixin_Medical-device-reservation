package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.QixieleixingDao;
import com.entity.QixieleixingEntity;
import com.service.QixieleixingService;
import com.entity.vo.QixieleixingVO;
import com.entity.view.QixieleixingView;

@Service("qixieleixingService")
public class QixieleixingServiceImpl extends ServiceImpl<QixieleixingDao, QixieleixingEntity> implements QixieleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QixieleixingEntity> page = this.selectPage(
                new Query<QixieleixingEntity>(params).getPage(),
                new EntityWrapper<QixieleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QixieleixingEntity> wrapper) {
		  Page<QixieleixingView> page =new Query<QixieleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<QixieleixingVO> selectListVO(Wrapper<QixieleixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public QixieleixingVO selectVO(Wrapper<QixieleixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<QixieleixingView> selectListView(Wrapper<QixieleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QixieleixingView selectView(Wrapper<QixieleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
