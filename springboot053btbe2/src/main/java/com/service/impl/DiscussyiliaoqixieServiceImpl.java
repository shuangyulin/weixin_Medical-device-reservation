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


import com.dao.DiscussyiliaoqixieDao;
import com.entity.DiscussyiliaoqixieEntity;
import com.service.DiscussyiliaoqixieService;
import com.entity.vo.DiscussyiliaoqixieVO;
import com.entity.view.DiscussyiliaoqixieView;

@Service("discussyiliaoqixieService")
public class DiscussyiliaoqixieServiceImpl extends ServiceImpl<DiscussyiliaoqixieDao, DiscussyiliaoqixieEntity> implements DiscussyiliaoqixieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyiliaoqixieEntity> page = this.selectPage(
                new Query<DiscussyiliaoqixieEntity>(params).getPage(),
                new EntityWrapper<DiscussyiliaoqixieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyiliaoqixieEntity> wrapper) {
		  Page<DiscussyiliaoqixieView> page =new Query<DiscussyiliaoqixieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussyiliaoqixieVO> selectListVO(Wrapper<DiscussyiliaoqixieEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussyiliaoqixieVO selectVO(Wrapper<DiscussyiliaoqixieEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussyiliaoqixieView> selectListView(Wrapper<DiscussyiliaoqixieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyiliaoqixieView selectView(Wrapper<DiscussyiliaoqixieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
