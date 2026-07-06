package com.example.springai1.controller;

import com.example.springai1.service.AiChatService;
import com.example.springai1.service.DateTimeTools;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Spring AI Tool Calling을 이용해서 “내일 날짜”를 AI가 답변하도록 만드는 예제 컨트롤러
//  사용자 요청
//  ↓
//ToolController2
//  ↓
//선택한 AI provider의 ChatClient 사용
//  ↓
//DateTimeTools를 Tool로 등록
//  ↓
//AI가 날짜 계산이 필요하다고 판단하면 DateTimeTools 호출
//  ↓
//최종 답변 반환
@RestController
@RequestMapping("/date")
public class ToolController2 {

    private final AiChatService aiChatService;

    public ToolController2(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @GetMapping("/ko")
    public String tool1(@RequestParam(name = "provider", defaultValue = "openai") String provider) {
        return aiChatService.client(provider)
                .prompt("내일은 몇일일까?")
                .tools(new DateTimeTools())
                .call()
                .content();
    }

    @GetMapping("/en")
    public String tool2(@RequestParam(name = "provider", defaultValue = "openai") String provider) {
        return aiChatService.client(provider)
                .prompt("What day is tomorrow?")
                .tools(new DateTimeTools())
                .call()
                .content();
    }
}
