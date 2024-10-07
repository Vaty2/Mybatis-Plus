package com.ppap.controller;

import com.ppap.domain.respone.Result;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("open_api")
public class OpenAPIController {

    @GetMapping("test")
    public Result TestOpenAPI(){
        return Result.success("Test");
    }
    @GetMapping("test/a")
    public Result TestOpenAPIA(){
        return Result.success("TestA");
    }
}
