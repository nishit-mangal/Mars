package com.Mars.Mars.Controllers;

import com.Mars.Mars.DTO.MarsResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/healthCheck")
    MarsResponse healthCheck(){
        return new MarsResponse(true,"Mars running...");
    }
}
