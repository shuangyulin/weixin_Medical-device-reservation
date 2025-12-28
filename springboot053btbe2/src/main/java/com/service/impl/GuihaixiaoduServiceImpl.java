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


import com.dao.GuihaixiaoduDao;
import com.entity.GuihaixiaoduEntity;
import com.service.GuihaixiaoduService;
import com.entity.vo.GuihaixiaoduVO;
import com.entity.view.GuihaixiaoduView;

@Service("guihaixiaoduService")
public class GuihaixiaoduServiceImpl extends ServiceImpl<GuihaixiaoduDao, GuihaixiaoduEntity> implements GuihaixiaoduService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GuihaixiaoduEntity> page = this.selectPage(
                new Query<GuihaixiaoduEntity>(params).getPage(),
                new EntityWrapper<GuihaixiaoduEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GuihaixiaoduEntity> wrapper) {
		  Page<GuihaixiaoduView> page =new Query<GuihaixiaoduView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<GuihaixiaoduVO> selectListVO(Wrapper<GuihaixiaoduEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GuihaixiaoduVO selectVO(Wrapper<GuihaixiaoduEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GuihaixiaoduView> selectListView(Wrapper<GuihaixiaoduEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GuihaixiaoduView selectView(Wrapper<GuihaixiaoduEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
