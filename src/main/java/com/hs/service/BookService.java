package com.hs.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.hs.dto.BookServiceRequestDto;
import com.hs.dto.BookServiceResponseDto;
import com.hs.dto.ChangeServiceStatusDto;
import com.hs.dto.ChangeServiceStatusResponseDto;
import com.hs.dto.Jobs;
import com.hs.dto.PriceDto;
import com.hs.entity.ListOfJobs;
import com.hs.entity.ServiceAdvisor;
import com.hs.entity.ServiceDetails;
import com.hs.entity.ServiceHistory;
import com.hs.entity.UserDetails;
import com.hs.repository.ListOfJobsRepository;
import com.hs.repository.ServiceAdvisorRepository;
import com.hs.repository.ServiceDetailsRepository;
import com.hs.repository.ServiceHistoryRepository;
import com.hs.repository.UserDetailsRepository;

@Service 
public class BookService {
    
    @Autowired 
    ServiceHistoryRepository serviceHistoryRepository;

    @Autowired 
    UserDetailsRepository userDetailsRepository;

    @Autowired 
    ServiceAdvisorRepository serviceAdvisorRepository;

    @Autowired 
    ListOfJobsRepository listOfJobsRepository;

    @Autowired 
    ServiceDetailsRepository serviceDetailsRepository;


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

    public List<ServiceAdvisor> getAllAdvisors() {

        List<ServiceAdvisor> advisors = serviceAdvisorRepository.findAll();

        return advisors;

    }

    public List<ListOfJobs> getAllJobs() {

        List<ListOfJobs> listOfJobs = listOfJobsRepository.findAll();

        return listOfJobs;

    }

    public ChangeServiceStatusResponseDto changeServiceStatus(ChangeServiceStatusDto request) {

        ChangeServiceStatusResponseDto response = new ChangeServiceStatusResponseDto();

        String status = request.getStatus();

        if(status.equals("PENDING")) {

            response.setMessage("Service status cant be PENDING");
            response.setJcNumber(request.getJcNumber());

            return response;

        }


        if(status.equals("WORK_IN_PROGRESS")) {


            ServiceHistory serviceHistory = serviceHistoryRepository.findByJcNumber(request.getJcNumber());

            if(!serviceHistory.getStatus().equals("PENDING")) {

                response.setMessage("To move Work in Progress, Service status has to be PENDING");
                response.setJcNumber(request.getJcNumber());

                return response;

            }


            serviceHistory.setServiceAdvisor(request.getServiceAdvisor());
            serviceHistory.setStatus(request.getStatus());

            serviceHistoryRepository.save(serviceHistory);

            response.setMessage("Service moved to work in progress");
            response.setJcNumber(request.getJcNumber());

            return response;

        }
        else if(status.equals("REPAIR_COMPLETE")) {

            ServiceHistory serviceHistory = serviceHistoryRepository.findByJcNumber(request.getJcNumber());

            if(!serviceHistory.getStatus().equals("WORK_IN_PROGRESS")) {

                response.setMessage("To move to Repair Complete, Service status has to be WORK IN PROGRESS");
                response.setJcNumber(request.getJcNumber());

                return response;

            }
            
            serviceHistory.setStatus(request.getStatus());
            serviceHistoryRepository.save(serviceHistory);

            for(Jobs jobs : request.getJobsData() ) {

                ServiceDetails serviceDetails = new ServiceDetails();
                
                serviceDetails.setJcNumber(request.getJcNumber());
                serviceDetails.setJob(jobs.getJob());
                serviceDetails.setPrice(jobs.getPrice());
                
                serviceDetailsRepository.save(serviceDetails);

            }



            response.setMessage("Service moved to Repair Complete");
            response.setJcNumber(request.getJcNumber());

            return response;

        }
        else if(status.equals("DELIVERED")) {

            ServiceHistory serviceHistory = serviceHistoryRepository.findByJcNumber(request.getJcNumber());

            if(!serviceHistory.getStatus().equals("REPAIR_COMPLETE")) {

                response.setMessage("To move to Delivered, Service status has to be REPAIR COMPLETE");
                response.setJcNumber(request.getJcNumber());

                return response;

            }

            serviceHistory.setStatus("DELIVERED");
            serviceHistoryRepository.save(serviceHistory);

            response.setJcNumber(request.getJcNumber());
            response.setMessage("Status changed to deliverd");

            return response;

        }

        return null;


    }


    public PriceDto getTotalPrice(ChangeServiceStatusDto request) {

        Integer price = serviceDetailsRepository.getTotalPriceOfService(request.getJcNumber());


        PriceDto response = new PriceDto();

        if(price != null) {

            response.setPrice(price);
            response.setMessage("Price Fetched Successfully");

        }
        else {

            response.setPrice(0);
            response.setMessage("Service not completed yet");

        }

        return response;


    }




}
