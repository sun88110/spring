//package com.yedam.app.emp.service.impl;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.stereotype.Service;
//
//import com.yedam.app.emp.mapper.DeptMapper;
//import com.yedam.app.emp.service.DeptService;
//import com.yedam.app.emp.service.DeptVO;
//import com.yedam.app.emp.service.EmpVO;
//
//import lombok.RequiredArgsConstructor;
//
//@Service // 비즈니스 로직을 가지는 Bean, AOP를 적용
//@RequiredArgsConstructor
//public class DeptServiceImpl implements DeptService {
//	
//	private final  DeptMapper deptMapper;
//
//	@Override
//	public List<DeptVO> findAll() {
//		
//		return deptMapper.selectDeptAll();
//	}
//
//	@Override
//	public DeptVO findByDepartmentId(DeptVO deptVO) {
//		
//		return deptMapper.selectDept(deptVO);
//	}
//
//	@Override
//	public int addEmpInfo(EmpVO empVO) {
//		int result = empMapper.insertEmp(empVO);
//		return result == 1 ? empVO.getEmployeeId() : -1;
//	}
//
//	@Override
//	public Map<String, Object> modifyEmpInfo(EmpVO empVO) {
//		Map<String, Object> map = new HashMap<>();
//		boolean inSuccessed = false;
//		
//		int result = empMapper.updateEmp(empVO.getEmployeeId(), empVO);
//		if( result == 1) {
//			inSuccessed = true;
//		}
//		
//		map.put("result", inSuccessed);
//		map.put("target", empVO);
//		/*
//		 { "result" : true,
//		   "target" : {
//		   	   "employeeId" : 100,
//		   	   "lastName" : "King",
//		   	   ...
//		 	   }
//		 }
//		 */
//		return map;
//	}
//
//	@Override
//	public Map<String, Object> removeEmpInfo(int empId) {
//		Map<String, Object> map = new HashMap<>();
//		// let map ={};
//		int result = empMapper.deleteEmp(empId);
//		if( result == 1) {
//			map.put("employeeId", empId); // { "employeeId" : 100}
//		}
//		return map;	
//	}
//}
