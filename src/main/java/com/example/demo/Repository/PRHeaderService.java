

package com.example.demo.Repository;

import com.example.demo.Dto.PRHeaderRequestDto;
import com.example.demo.Dto.PRHeaderResponseDto;

public interface PRHeaderService {

    PRHeaderResponseDto createPR(
            PRHeaderRequestDto requestDto);

    PRHeaderResponseDto updatePR(
            Long id,
            PRHeaderRequestDto requestDto);
}