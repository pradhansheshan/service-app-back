package com.hs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hs.dto.BookServiceRequestDto;
import com.hs.dto.BookServiceResponseDto;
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
    
}
