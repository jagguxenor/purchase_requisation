

package com.example.demo.Srvice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.PRHeaderRequestDto;
import com.example.demo.Dto.PRHeaderResponseDto;
import com.example.demo.Entity.PRHeader;
import com.example.demo.Repository.PRHeaderRepository;
import com.example.demo.Util.PRStatus;

@Service
public class PRHeaderServiceImpl
        implements PRHeaderService {

    @Autowired
    private PRHeaderRepository prHeaderRepository;

    @Override
    public PRHeaderResponseDto createPR(
            PRHeaderRequestDto requestDto) {

        PRHeader prHeader = new PRHeader();

        prHeader.setPrNumber(
                requestDto.getPrNumber());

        prHeader.setDescription(
                requestDto.getDescription());

        prHeader.setRequesterId(
                requestDto.getRequesterId());

        prHeader.setDepartment(
                requestDto.getDepartment());

        prHeader.setPreferredVendorId(
                requestDto.getPreferredVendorId());

        prHeader.setEstimatedTotal(
                requestDto.getEstimatedTotal());

        prHeader.setTax(
                requestDto.getTax());

        prHeader.setPaymentTerms(
                requestDto.getPaymentTerms());

        prHeader.setStatus(
                PRStatus.PENDING);

        PRHeader savedPR =
                prHeaderRepository.save(prHeader);

        PRHeaderResponseDto response =
                new PRHeaderResponseDto();

        response.setId(savedPR.getId());

        response.setPrNumber(
                savedPR.getPrNumber());

        response.setDescription(
                savedPR.getDescription());

        response.setRequesterId(
                savedPR.getRequesterId());

        response.setDepartment(
                savedPR.getDepartment());

        response.setPreferredVendorId(
                savedPR.getPreferredVendorId());

        response.setEstimatedTotal(
                savedPR.getEstimatedTotal());

        response.setTax(
                savedPR.getTax());

        response.setPaymentTerms(
                savedPR.getPaymentTerms());

        response.setStatus(
                savedPR.getStatus());

        return response;
    }

    @Override
    public PRHeaderResponseDto updatePR(
            Long id,
            PRHeaderRequestDto requestDto) {

        PRHeader prHeader =
                prHeaderRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "PR Not Found"));

        prHeader.setPrNumber(
                requestDto.getPrNumber());

        prHeader.setDescription(
                requestDto.getDescription());

        prHeader.setRequesterId(
                requestDto.getRequesterId());

        prHeader.setDepartment(
                requestDto.getDepartment());

        prHeader.setPreferredVendorId(
                requestDto.getPreferredVendorId());

        prHeader.setEstimatedTotal(
                requestDto.getEstimatedTotal());

        prHeader.setTax(
                requestDto.getTax());

        prHeader.setPaymentTerms(
                requestDto.getPaymentTerms());

        PRHeader updatedPR =
                prHeaderRepository.save(prHeader);

        PRHeaderResponseDto response =
                new PRHeaderResponseDto();

        response.setId(updatedPR.getId());

        response.setPrNumber(
                updatedPR.getPrNumber());

        response.setDescription(
                updatedPR.getDescription());

        response.setRequesterId(
                updatedPR.getRequesterId());

        response.setDepartment(
                updatedPR.getDepartment());

        response.setPreferredVendorId(
                updatedPR.getPreferredVendorId());

        response.setEstimatedTotal(
                updatedPR.getEstimatedTotal());

        response.setTax(
                updatedPR.getTax());

        response.setPaymentTerms(
                updatedPR.getPaymentTerms());

        response.setStatus(
                updatedPR.getStatus());

        return response;
    }
}