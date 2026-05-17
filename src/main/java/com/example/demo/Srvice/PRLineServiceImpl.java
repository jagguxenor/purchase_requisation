// ==========================================
// SERVICE IMPLEMENTATION
// File: Service/PRLineServiceImpl.java
// ==========================================

package com.example.demo.Srvice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.PRLineRequestDto;
import com.example.demo.Dto.PRLineResponseDto;
import com.example.demo.Entity.PRHeader;
import com.example.demo.Entity.PRLine;
import com.example.demo.Repository.PRHeaderRepository;
import com.example.demo.Repository.PRLineRepository;
import com.example.demo.Util.PRStatus;

@Service
public class PRLineServiceImpl
        implements PRLineService {

    @Autowired
    private PRLineRepository prLineRepository;

    @Autowired
    private PRHeaderRepository prHeaderRepository;

    @Override
    public PRLineResponseDto createPRLine(
            PRLineRequestDto requestDto) {

        PRHeader prHeader =
                prHeaderRepository.findById(
                        requestDto.getPrId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "PR Not Found"));

        PRLine prLine = new PRLine();

        prLine.setItem(
                requestDto.getItem());

        prLine.setDescription(
                requestDto.getDescription());

        prLine.setQuantity(
                requestDto.getQuantity());

        prLine.setUnitCost(
                requestDto.getUnitCost());

        prLine.setTotalCost(
                requestDto.getTotalCost());

        prLine.setNeedByDate(
                requestDto.getNeedByDate());

        prLine.setStatus(
                PRStatus.PENDING);

        prLine.setPrHeader(prHeader);

        PRLine savedLine =
                prLineRepository.save(prLine);

        PRLineResponseDto response =
                new PRLineResponseDto();

        response.setId(savedLine.getId());

        response.setItem(
                savedLine.getItem());

        response.setDescription(
                savedLine.getDescription());

        response.setQuantity(
                savedLine.getQuantity());

        response.setUnitCost(
                savedLine.getUnitCost());

        response.setTotalCost(
                savedLine.getTotalCost());

        response.setNeedByDate(
                savedLine.getNeedByDate());

        response.setStatus(
                savedLine.getStatus());

        response.setPrId(
                savedLine.getPrHeader().getId());

        return response;
    }

    @Override
    public PRLineResponseDto updatePRLine(
            Long id,
            PRLineRequestDto requestDto) {

        PRLine prLine =
                prLineRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "PR Line Not Found"));

        prLine.setItem(
                requestDto.getItem());

        prLine.setDescription(
                requestDto.getDescription());

        prLine.setQuantity(
                requestDto.getQuantity());

        prLine.setUnitCost(
                requestDto.getUnitCost());

        prLine.setTotalCost(
                requestDto.getTotalCost());

        prLine.setNeedByDate(
                requestDto.getNeedByDate());

        PRLine updatedLine =
                prLineRepository.save(prLine);

        PRLineResponseDto response =
                new PRLineResponseDto();

        response.setId(updatedLine.getId());

        response.setItem(
                updatedLine.getItem());

        response.setDescription(
                updatedLine.getDescription());

        response.setQuantity(
                updatedLine.getQuantity());

        response.setUnitCost(
                updatedLine.getUnitCost());

        response.setTotalCost(
                updatedLine.getTotalCost());

        response.setNeedByDate(
                updatedLine.getNeedByDate());

        response.setStatus(
                updatedLine.getStatus());

        response.setPrId(
                updatedLine.getPrHeader().getId());

        return response;
    }
}