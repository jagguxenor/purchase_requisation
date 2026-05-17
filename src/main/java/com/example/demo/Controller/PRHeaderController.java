// ==========================================
// CONTROLLER
// File: Controller/PRHeaderController.java
// ==========================================

package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Dto.PRHeaderRequestDto;
import com.example.demo.Dto.PRHeaderResponseDto;
import com.example.demo.Srvice.PRHeaderService;


@RestController
@RequestMapping("/pr-header")
public class PRHeaderController {

    @Autowired
    private PRHeaderService prHeaderService;

    @PostMapping
    public ResponseEntity<PRHeaderResponseDto>
    createPR(
            @RequestBody
            PRHeaderRequestDto requestDto) {

        return ResponseEntity.ok(
                prHeaderService.createPR(requestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PRHeaderResponseDto>
    updatePR(
            @PathVariable Long id,

            @RequestBody
            PRHeaderRequestDto requestDto) {

        return ResponseEntity.ok(
                prHeaderService.updatePR(
                        id,
                        requestDto));
    }
}