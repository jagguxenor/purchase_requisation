// ==========================================
// CONTROLLER
// File: Controller/PRLineController.java
// ==========================================

package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Dto.PRLineRequestDto;
import com.example.demo.Dto.PRLineResponseDto;
import com.example.demo.Srvice.PRLineService;


@RestController
@RequestMapping("/pr-line")
public class PRLineController {

    @Autowired
    private PRLineService prLineService;

    @PostMapping
    public ResponseEntity<PRLineResponseDto>
    createPRLine(
            @RequestBody
            PRLineRequestDto requestDto) {

        return ResponseEntity.ok(
                prLineService.createPRLine(
                        requestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PRLineResponseDto>
    updatePRLine(
            @PathVariable Long id,

            @RequestBody
            PRLineRequestDto requestDto) {

        return ResponseEntity.ok(
                prLineService.updatePRLine(
                        id,
                        requestDto));
    }
}