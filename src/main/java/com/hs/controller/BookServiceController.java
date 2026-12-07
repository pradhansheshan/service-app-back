package com.hs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hs.dto.BookServiceRequestDto;
import com.hs.dto.BookServiceResponseDto;
import com.hs.dto.ChangeServiceStatusDto;
import com.hs.dto.ChangeServiceStatusResponseDto;
import com.hs.dto.PageDto;
import com.hs.dto.PriceDto;
import com.hs.entity.ListOfJobs;
import com.hs.entity.ServiceAdvisor;
import com.hs.entity.ServiceHistory;
import com.hs.service.BookService;

@RestController
@RequestMapping("/api")
public class BookServiceController {

    @Autowired 
    BookService bookService;

    @PostMapping("/saveService")
    public BookServiceResponseDto saveNewService(@RequestBody BookServiceRequestDto request) {

        BookServiceResponseDto response = bookService.saveNewService(request);

        return response;
    }
    
    @PostMapping("/getServiceHistroy")
    public Page<ServiceHistory> getServiceHistory(@RequestBody PageDto request) {

        return bookService.getAllServiceHistory(request.getPage(), request.getSize());

    }

    @GetMapping("/getAllServiceAdvisor")
    public List<ServiceAdvisor> getAllServiceAdvisor() {

        return bookService.getAllAdvisors();

    }

    @PostMapping("/changeServiceStatus")
    public ChangeServiceStatusResponseDto changeServiceStatus(@RequestBody ChangeServiceStatusDto request) {

        return bookService.changeServiceStatus(request);

    }

    @PostMapping("/getAllJobs")
    public List<ListOfJobs> getAllJobs() {
        return bookService.getAllJobs();
    }

    @PostMapping("/getTotalPrice")
    public PriceDto getTotalPrice(@RequestBody ChangeServiceStatusDto request) {

        return  bookService.getTotalPrice(request);

    }

}
