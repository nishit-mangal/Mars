package com.Mars.Mars.Controllers;

import com.Mars.Mars.DTO.MarsResponseDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/healthCheck")
    MarsResponseDTO healthCheck(){
        return new MarsResponseDTO(true,"Mars running...");
    }
}
