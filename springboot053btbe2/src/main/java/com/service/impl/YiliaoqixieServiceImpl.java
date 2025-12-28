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


import com.dao.YiliaoqixieDao;
import com.entity.YiliaoqixieEntity;
import com.service.YiliaoqixieService;
import com.entity.vo.YiliaoqixieVO;
import com.entity.view.YiliaoqixieView;

@Service("yiliaoqixieService")
public class YiliaoqixieServiceImpl extends ServiceImpl<YiliaoqixieDao, YiliaoqixieEntity> implements YiliaoqixieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YiliaoqixieEntity> page = this.selectPage(
                new Query<YiliaoqixieEntity>(params).getPage(),
                new EntityWrapper<YiliaoqixieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YiliaoqixieEntity> wrapper) {
		  Page<YiliaoqixieView> page =new Query<YiliaoqixieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YiliaoqixieVO> selectListVO(Wrapper<YiliaoqixieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YiliaoqixieVO selectVO(Wrapper<YiliaoqixieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YiliaoqixieView> selectListView(Wrapper<YiliaoqixieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YiliaoqixieView selectView(Wrapper<YiliaoqixieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
