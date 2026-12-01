package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


// 요청한 웹브라우저에 문자열을 응답합니다.
@RestController
@RequestMapping("/api")
public class GreetingController {
    
    //요청방법 + 요청주소 (URI: 부분주소) 를 스프링컨트롤러의 메소드와 매핑
    // 매핑함수는 스프링에 만들어져 있음
    // 요청방법 Mapping(/uri) {...}
    @GetMapping("/hello")
    @ResponseBody
   public String hello(
      @RequestParam (name = "name", defaultValue = "레이")
       String name,
      @RequestParam (name = "age", required = false)
       Integer age,
       @RequestParam (name = "address", defaultValue = "부산")
       String address
   ) {
      if (age == null) {
        return "안녕, " + name + " !반가워.";
      }
       return "안녕, " + name + "!" + age + "살이구나";
   }
   
    // @PathVariable: 홈페이지 URI 경로에 바뀌는 데이터가 있는 경우
    @GetMapping("/hello/{ko}/{message}")
    @ResponseBody 
    public String pathHello(
        @PathVariable String ko,
        @PathVariable String message) {
        return ko + "인사말: " + message;
    }
    
  
    
   
}

