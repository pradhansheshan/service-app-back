package com.hs.dto;

import java.util.List;

public class ChangeServiceStatusDto {

    String jcNumber;
    String serviceAdvisor;
    String status;
    List<Jobs> jobsData; 


    public String getJcNumber() {
        return jcNumber;
    }
    public void setJcNumber(String jcNumber) {
        this.jcNumber = jcNumber;
    }
    public String getServiceAdvisor() {
        return serviceAdvisor;
    }
    public void setServiceAdvisor(String serviceAdvisor) {
        this.serviceAdvisor = serviceAdvisor;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public List<Jobs> getJobsData() {
        return jobsData;
    }
    public void setJobsData(List<Jobs> jobsData) {
        this.jobsData = jobsData;
    }

    

}
