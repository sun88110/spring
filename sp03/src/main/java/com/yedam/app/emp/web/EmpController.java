package com.yedam.app.emp.web;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.yedam.app.emp.service.EmpService;
import com.yedam.app.emp.service.EmpVO;

@Controller // DispacherServlet과 관련
public class EmpController {
	private final EmpService empService;
	//private final EmpService empService = new EmpServiceImpl(); 이렇게하던가 아래처럼 하던가 둘 중하나를 하자 final이잔하
	@Autowired
	public EmpController(EmpService empService) {
		this.empService = empService;
	}
	
	// GET  : 빈페이지, 조회 
	// POST : 데이터 조작(등록, 수정, 숙제)
	
	// 전체조회
	@GetMapping("empList") //Model = Request + Response
	public String empList(Model model) {
		// 1) 제공할 서비스 수행 
		List<EmpVO> list = empService.findAll();
		// 2) 클라이언트에 전달할 데이터 담기
		model.addAttribute("emps", list);
		// 3) 데이터를 출력할 페이지 선택
		return "emp/list"; // 페이지 이름은 '/'로 시작하면 안됨.
		// prefix => classpath:/templates//emp/list가 되버림
		// subfix => .html
	}
	// 단건조회
	@GetMapping("empInfo") // QueryString 을 처리할수 있는 객체는 커맨드 객체 or @RequestParam
	public String empInfo(EmpVO empVO, Model model) {
		EmpVO findVO = empService.findByEmployeeId(empVO);
		model.addAttribute("emp", findVO);
		return "emp/info";
	}
	// 등록 - 페이지
	@GetMapping("empInsert")
	public String empInsertForm() {
		return "emp/insert";
	}
	// 등록 - 처리
	@PostMapping("empInsert")// <form/> = QueryString
	public String empInsertProcess(EmpVO empVO) {
		int eid = empService.addEmpInfo(empVO);
		return "redirect:empInfo?employeeId=" + eid;
	}
	// 수정 - 페이지 => 단건조회
	@GetMapping("empUpdate")
	public String empUpdateFrom(EmpVO empVO, Model model) {
		EmpVO findVO = empService.findByEmployeeId(empVO);
		model.addAttribute("emp", findVO);
		return "emp/update";
	}
	// 수정 - 처리 => 등록을 처리하는 컨트롤러
	@PostMapping("empUpdate")
	@ResponseBody // AJAX, 순수하게 데이터만 반환 AJAX는 JSON을 주로 사용함
	public Map<String, Object> empUdateProcess
							(@RequestBody EmpVO empVO){ // JSON을 사용하겠다 선언
		return empService.modifyEmpInfo(empVO);
	}
	// 단건삭제
	@GetMapping("empDelete") // empDelete?empId=value
	public String empDelete(Integer empId) {
		empService.removeEmpInfo(empId);
		return "redirect:empList";
	}
}
