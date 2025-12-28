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


import com.dao.ZuyongyudingDao;
import com.entity.ZuyongyudingEntity;
import com.service.ZuyongyudingService;
import com.entity.vo.ZuyongyudingVO;
import com.entity.view.ZuyongyudingView;

@Service("zuyongyudingService")
public class ZuyongyudingServiceImpl extends ServiceImpl<ZuyongyudingDao, ZuyongyudingEntity> implements ZuyongyudingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZuyongyudingEntity> page = this.selectPage(
                new Query<ZuyongyudingEntity>(params).getPage(),
                new EntityWrapper<ZuyongyudingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZuyongyudingEntity> wrapper) {
		  Page<ZuyongyudingView> page =new Query<ZuyongyudingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZuyongyudingVO> selectListVO(Wrapper<ZuyongyudingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZuyongyudingVO selectVO(Wrapper<ZuyongyudingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZuyongyudingView> selectListView(Wrapper<ZuyongyudingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZuyongyudingView selectView(Wrapper<ZuyongyudingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
