package com.yedam.app;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.util.HtmlUtils;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class GreetingController {

    private final SimpMessagingTemplate template;

  @MessageMapping("/hello")
  @SendTo("/topic/greetings")
  public Greeting greeting(HelloMessage message) throws Exception {
    Thread.sleep(1000); // simulated delay
    return new Greeting("Hello, " + HtmlUtils.htmlEscape(message.getName()) + "!");
  }
  
  @GetMapping("/notice/insert")
  @ResponseBody
  public String notice() {
      // 등록처리 서비스 호출
      
      //메시지 전송
      this.template.convertAndSend("/topic/notice", new HelloMessage("게시글등록"));
      
      return "ok";
  }

}