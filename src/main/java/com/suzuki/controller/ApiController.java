package com.suzuki.controller;

import com.suzuki.dto.RegisterDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:1234")
public class ApiController {

    @PostMapping("/save")
    public void save(@RequestBody RegisterDTO dto){
        System.err.println(dto);
    }

}
