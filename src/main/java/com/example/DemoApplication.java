// 소스 코드가 속한 그룹에 대한 정의
package com.example.demo;

// Spring Boot 라이브러리에서 웹 기능 구현에 필요한 도구를 Import
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// 사용자의 웹페이지 접속 요청 처리 및 응답 내용을 구성하는 컨트롤러 클래스 정의
@SpringBootApplication
@RestController
public class DemoApplication {

    // Java 어플리케이션 실행 시 가장 먼저 호출되는 구문
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // 웹 요청 처리
    // @GetMapping("/"): 사용자가 브라우저 주소창에 '/' 경로로 들어왔을 때 아래 메서드를 실행
    // home(): 실제 사용자 브라우저로 보낼 데이터를 정의
    @GetMapping("/")
    public String home() {
        return "<h1>Hello, Blue-Green Deployment! (Version 1)</h1>";
    }
}
