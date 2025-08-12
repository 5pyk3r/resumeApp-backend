package com.resume.app.resumeapp.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ResumeAppController {

    public ResponseEntity<String> doEcho(@PathVariable String message){
        return ResponseEntity.ok("Echo: " + message);
    }
}
