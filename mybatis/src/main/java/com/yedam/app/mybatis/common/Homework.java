package com.yedam.app.mybatis.common;

import java.util.List;

import com.yedam.app.mybatis.mapper.DeptMapper;
import com.yedam.app.mybatis.mapper.DeptMapperImpl;
import com.yedam.app.mybatis.service.DeptVO;

public class Homework {
	private static DeptMapper deptMap = new DeptMapperImpl();

	public static void main(String[] args) {
		// selectAll();
		// selectInfo();
		// insertInfo();
		// updateInfo();
		 deleteInfo();
	}

	public static void selectAll() {
		List<DeptVO> list = deptMap.selectAll();
		for (DeptVO dept : list) {
			System.out.println(dept);
		}
	}

	public static void selectInfo() {
		DeptVO dept = new DeptVO();
		dept.setDepartmentId(100);

		DeptVO findVO = deptMap.selectInfo(dept);
		System.out.println(findVO);
	}

	public static void insertInfo() {
		DeptVO dept = new DeptVO();
		dept.setDepartmentName("KINGDAM");
		dept.setManagerId(100);
		dept.setLocationId(1700);

		int result = deptMap.insertInfo(dept);
		System.out.println(result);
	}

	public static void updateInfo() {
		DeptVO dept = new DeptVO();
		dept.setDepartmentName("GGINGDAM");
		dept.setManagerId(200);
		dept.setDepartmentId(981);
		int result = deptMap.updateInfo(dept);
		System.out.println(result);
	}
	public static void deleteInfo() {
 		int result = deptMap.deleteInfo(981);
		System.out.println(result);
	}

}
