package com.yedam.app.mybatis.mapper;

import java.util.List;

import com.yedam.app.mybatis.service.DeptVO;

public interface DeptMapper {
	public List<DeptVO> selectAll();
	
	public DeptVO selectInfo(DeptVO dept);
	
	public int insertInfo(DeptVO dept);
	
	public int updateInfo(DeptVO dept);
	
	public int deleteInfo(int empId);
}
