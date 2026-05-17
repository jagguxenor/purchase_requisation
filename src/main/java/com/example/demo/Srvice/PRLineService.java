// ==========================================
// SERVICE INTERFACE
// File: Service/PRLineService.java
// ==========================================

package com.example.demo.Srvice;

import com.example.demo.Dto.PRLineRequestDto;
import com.example.demo.Dto.PRLineResponseDto;

public interface PRLineService {

    PRLineResponseDto createPRLine(
            PRLineRequestDto requestDto);

    PRLineResponseDto updatePRLine(
            Long id,
            PRLineRequestDto requestDto);
}