package com.yedam.app.common.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.yedam.app.emp.service.EmpService;
import com.yedam.app.emp.service.EmpVO;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor //생성자 아니면 섹터 둘중 하나를 해야되는데 DI를 생성자로 주입하기 위해서 사용하는 어노테이션
public class ThymeleafController {
	
	private final EmpService empService;
	
	@GetMapping("thymeleaf")
	public String thymeleaf(Model model) {
		List<EmpVO> list = empService.findAll(); //empService 생성자를 RequiredArgsConstructor로 구동한다
		model.addAttribute("list", list); //여기서 가르키는 list는 model이라는 객체를 기반으로 넘어온다
		
		EmpVO empVO = new EmpVO();
		empVO.setEmployeeId(100);
		EmpVO findVO = empService.findByEmployeeId(empVO);
		model.addAttribute("info", findVO);
		return "common";
	}
}
