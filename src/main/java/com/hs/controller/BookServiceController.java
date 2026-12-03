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
import com.hs.dto.PageDto;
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

}
