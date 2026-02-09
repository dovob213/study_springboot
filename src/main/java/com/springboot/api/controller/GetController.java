package com.springboot.api.controller;

import com.springboot.api.dto.MemberDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/get-api")
public class GetController {

    // 예제 5.26
    private final Logger LOGGER = LoggerFactory.getLogger(GetController.class);


    // http://localhost:9091/api/v1/get-api/hello
    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    public String getHello() {
        // 예제 5.27
        LOGGER.info("getHello 메소드가 호출되었습니다.");

        return "hello";
    }    // reqMapping 만 쓰기보다, 어노테이션 지정 -> 요청 형식을 GET으로만 설정.

    // http://localhost:9091/api/v1/get-api/name
    @RequestMapping(value = "/name")
    public String getName() {
        // 예제 5.27
        LOGGER.info("getName 메소드가 호출되었습니다.");
        return "hello";
    }
    // 매개변수 없는 버전       ( 실무에서 거의 안쓰인다. )

    // @RequestMapping로 하긴 헀는데 굳이 보자면 @GetMapping 로 해야 함
    @RequestMapping(value = "/variable1/{variable}")
    public String getVar1(@PathVariable String variable) {
        // 예제 5.28
        LOGGER.info("@PathVariable을 통해 들어온 값 : {}", variable);
        return variable;
    }

    @RequestMapping(value = "/variable2/{var}")
    public String getVar2(@PathVariable("var") String var2) {
        return var2;
    }

    // http://localhost:9091/api/v1/get-api/request1?name=222&email=naver&organization=kau
    @GetMapping(value = "request1")
    public String getRequsetParam1(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String organization
    ) {
        return name + " " + email + " " + organization;
    }

    @GetMapping(value = "/request2")
    public String getRequsetParam2(@RequestParam Map<String, String> param) {
        StringBuilder sb = new StringBuilder();

        param.entrySet().forEach(m -> {
            sb.append(m.getKey() + " : " + m.getValue() + "\n");
        });

        return sb.toString();
    }

    @GetMapping(value = "/req3")
    public String getRequsetParam3(MemberDto memberDto) {
        //return memberDto.getName() +  " " + memberDto.getEmail() + " " + memberDto.getOrganization(); 이를 아래로 대체하자
        return memberDto.toString();
    }


    // swag on me
//    @ApiOperation(value = "GET 메소드 예제", notes = "@RequestParam을 활용한 GET Method")
//    @GetMapping(value = "/request1")
//    public String getRequestParam1(
//            @ApiParam(value = "이름", required = true) @RequestParam String name,
//            @ApiParam(value = "이메일", required = true) @RequestParam String email,
//            @ApiParam(value = "회사", required = true) @RequestParam String organization) {
//        return name + " " + email + " " + organization;
//    }

    @Operation(summary = "GET 메소드 예제", description = "@RequestParam을 활용한 GET Method")
    @GetMapping(value = "/req1")
    public String getRequestParam1(
            @Parameter(description = "이름", required = true) @RequestParam String name,
            @Parameter(description = "이메일", required = true) @RequestParam String email,
            @Parameter(description = "회사", required = true) @RequestParam String organization) {
        return name + " " + email + " " + organization;
    }
}






