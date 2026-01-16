package com.yedam.app.mapper;

import java.util.List;

import com.yedam.app.service.EmpVO;

public interface EmpMapper {
	// 전체조회
	public List<EmpVO> selectAll();
}
