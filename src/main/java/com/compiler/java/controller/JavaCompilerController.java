package com.compiler.java.controller;

import com.compiler.java.dto.CodeRequest;
import com.compiler.java.service.JavaCompilerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JavaCompilerController {
    private final JavaCompilerService javaCompilerService;

    public JavaCompilerController(JavaCompilerService javaCompilerService) {
        this.javaCompilerService = javaCompilerService;
    }

    @PostMapping("/compile")
    public ResponseEntity<?> compileCode(@RequestBody CodeRequest request) {
        return javaCompilerService.compileCode(request);
    }
}
