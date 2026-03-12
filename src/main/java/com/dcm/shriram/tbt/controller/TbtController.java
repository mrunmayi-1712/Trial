package com.dcm.shriram.tbt.controller;

import com.dcm.shriram.tbt.entity.TbtHeader;
import com.dcm.shriram.tbt.service.TbtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tbt")
@CrossOrigin(origins = "*")
public class TbtController {

    @Autowired
    private TbtService tbtService;

    @PostMapping("/submit")
    public ResponseEntity<TbtHeader> submitTbt(@RequestBody TbtHeader tbtHeader) {
        TbtHeader saved = tbtService.saveTbtForm(tbtHeader);
        return ResponseEntity.ok(saved);
        
       
    }
}