package com.yedam.app.board.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.yedam.app.board.service.BoardService;
import com.yedam.app.board.service.BoardVO;

import lombok.RequiredArgsConstructor;

@Controller // DispatcherServlet에게 정보를 전달
@RequiredArgsConstructor // final 필드를 사용할 경우엔 자동생성자를 만들기 위해 이걸 달아줘야된다
public class BoardController {
	private final BoardService boardService;
	
	// 게시글 전체조회
	@GetMapping("boardList")
	public String boardList(Model model) {
		//1) 제공할 서비스
		List<BoardVO> list = boardService.findAll();
		//2) 페이지에 전달할 데이터
		model.addAttribute("boards", list);
		//3) 사용할 페이지
		return "board/list";
	}
	
	// 게시글 상세조회
	@GetMapping("boardInfo") // QueryString(커맨드객체, @RequestParam) 현재쓰는 방식은 커맨드 객체
	public String boardInfo(BoardVO boardVO,Model model) {
		BoardVO findVO = boardService.findByBno(boardVO); //findByBno로 메소드값을 받아서 findVO로 모델을 웹으로 넘긴다
		model.addAttribute("board", findVO);
		System.out.print(findVO);
		return "board/info";
	}
	
	// 게시글 등록 - 페이지 요청
	@GetMapping("boardInsert")
	public String boardInsertForm() {
		return "board/insert";
	}
	
	// 게시글 - 처리
	@PostMapping("boardInsert") // 페이지 전환을 전재로 하던가 막던가 둘중하나를 처리할거임 
	//페이지전환 => 무조껀 전환할떄 폼 방식을씀<form/> => QueryString => 데이터를 여러개를 받으니까 커맨드 객체 사용 
	public String boardInsertProcess(BoardVO boardVO) {
		int bno = boardService.addInfo(boardVO);
		return "redirect:/boardInfo?bno=" + bno;
	}
}
