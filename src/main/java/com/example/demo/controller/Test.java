package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/Daniels/api")
public class Test {
    @RequestMapping ("/test")
    public ResponseEntity <String> test ( ){
        return ResponseEntity.ok("Ok");
    }
    @RequestMapping ("/holamundo")
    public ResponseEntity <String> holamundo ( ){
        return ResponseEntity.ok("hola mundo Ok");
    }
    @RequestMapping ("/random")
    public ResponseEntity <String> random ( ){
        double num = Math.random();

        return ResponseEntity.ok("Este es tu numero "+ num);
    }
    @RequestMapping ("/random2")
    public ResponseEntity <Integer> random2 ( ){
        int num = (int)(Math.random()*100)+1;

        return ResponseEntity.ok(num);
    }
}
