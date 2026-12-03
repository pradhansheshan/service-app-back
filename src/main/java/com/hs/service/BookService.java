package com.hs.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.hs.dto.BookServiceRequestDto;
import com.hs.dto.BookServiceResponseDto;
import com.hs.entity.ServiceHistory;
import com.hs.entity.UserDetails;
import com.hs.repository.ServiceHistoryRepository;
import com.hs.repository.UserDetailsRepository;

@Service 
public class BookService {
    
    @Autowired 
    ServiceHistoryRepository serviceHistoryRepository;

    @Autowired 
    UserDetailsRepository userDetailsRepository;

    public BookServiceResponseDto saveNewService(BookServiceRequestDto request) {

        Optional<UserDetails> userDetail = userDetailsRepository.findByVinNo(request.getVin());

        BookServiceResponseDto response = new BookServiceResponseDto();

        if(userDetail.isEmpty()) {
            response.setMessage("VIN Number doesnot exist");
            return response;
        }

        // if VIN number exist

        ServiceHistory serviceHistory = new ServiceHistory();

        serviceHistory.setServiceDate(request.getDate());
        serviceHistory.setVinNo(request.getVin().toUpperCase());
        serviceHistory.setServiceType(request.getServiceType().toUpperCase());
        serviceHistory.setStatus("PENDING");

        String jcNumber = generateJcNumber();

        serviceHistory.setJcNumber(jcNumber);

        serviceHistoryRepository.save(serviceHistory);

        response.setCustomerName(userDetail.get().getCustomerName());
        response.setJcNumber(jcNumber);
        response.setMobile(userDetail.get().getMobileNumber());
        response.setRegistration(userDetail.get().getRegistrationNumber());
        response.setStatus("PENDING");
        response.setMessage("Service booked successfully");
        response.setVin(request.getVin());

        return response;

    }

    public String generateJcNumber() {
        String lastJCNumber = serviceHistoryRepository.findLastJcNumber();
        String newJcNumber = "";
        if(lastJCNumber != null) {
            String numericPart = lastJCNumber.substring(3);
            int intNumberPart = Integer.parseInt(numericPart);
            intNumberPart = intNumberPart + 1;
            newJcNumber = "JC-" + String.format("%05d" , intNumberPart);
        }
        else {
            newJcNumber = "JC-00001";
        }
        return newJcNumber;
    }

    public Page<ServiceHistory> getAllServiceHistory(int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));

        Page<ServiceHistory> list = serviceHistoryRepository.findAll(pageable);

        return list;

    }



}
