package com.yedam.app.emp.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.yedam.app.emp.service.DeptVO;

public interface DeptMapper {
	public List<DeptVO> selectDeptAll();
	public DeptVO selectDept(DeptVO deptVO);
	public int insertDept(DeptVO deptVO);
	public int updateDept(@Param("did") int departmentId,
						@Param("dept") DeptVO empVO);
	public int deleteDept(int departmentId);
}
