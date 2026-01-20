package com.yedam.app.board.service;

import java.util.Date;

import lombok.Data;

@Data // @Getter/Setter/ToString/EqualsAndHashCode/NoArgsConstrctor 직접 일할땐 하나씩 직접 달자
public class BoardVO {
	private Integer bno;
	private String title;
	private String contents;
	private String writer;
	private Date regdate;
	private Date updateddate;
	private String image;
}
