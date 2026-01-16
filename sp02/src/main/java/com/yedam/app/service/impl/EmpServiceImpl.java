package com.yedam.app.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yedam.app.mapper.EmpMapper;
import com.yedam.app.service.EmpService;
import com.yedam.app.service.EmpVO;

@Service // 비즈니스 로직(실제 기능)에 해당하는 객체를 의미
		 // AOP를 적용하는 객체를 의미
public class EmpServiceImpl implements EmpService {
	
	private EmpMapper empMapper;
	
	@Autowired // 생성자가 하나일 경우 무조껀 생성자 주입
	public EmpServiceImpl(EmpMapper empMapper) {
		this.empMapper = empMapper;
	}
	
	@Override
	public List<EmpVO> findAll() {
		// 사원전체조회
		return empMapper.selectAll();
	}

}
