package com.yedam.app.emp.service;

import java.util.List;
import java.util.Map;

public interface DeptService {
	//사원전체조회
	public List<DeptVO> findAll();
	//사원상세조회
	public DeptVO findByDepartmentId(DeptVO deptVO);
	//사원등록
	public int addDeptInfo(DeptVO deptVO);
	//사원수정
	public Map<String, Object> modifyDeptInfo(DeptVO deptVO);
	//사원삭제
	public Map<String, Object>removeDeptInfo(int deptId);
}
