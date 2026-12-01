package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


// 요청한 웹브라우저에 문자열을 응답합니다.
@RestController
// 컨트롤러를 찾는 부모서브폴더 공통주소
@RequestMapping ("/api")
public class AiChatController {
    // 스프링웹서버가 ai 클라이언트 역할을 할 변수 ChatClient
    private final ChatClient chatClient;

    public AiChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // /chat
    @GetMapping("/chat")
    public String chat(
        @RequestParam (name="question", defaultValue = "안녕, AI") String question){
        return chatClient.prompt()
            .user(question)
            .call()
            .content();
    

        }

    
    
}
    
   


