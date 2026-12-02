package com.hs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "service_advisor")
public class ServiceAdvisor {

    @Id
    private Integer id;

    @Column(name = "service_advisor_name", length = 45)
    private String serviceAdvisorName;

    @Column(name = "service_advisor_mobile_number", length = 10)
    private String serviceAdvisorMobileNumber;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getServiceAdvisorName() {
        return serviceAdvisorName;
    }

    public void setServiceAdvisorName(String serviceAdvisorName) {
        this.serviceAdvisorName = serviceAdvisorName;
    }

    public String getServiceAdvisorMobileNumber() {
        return serviceAdvisorMobileNumber;
    }

    public void setServiceAdvisorMobileNumber(String serviceAdvisorMobileNumber) {
        this.serviceAdvisorMobileNumber = serviceAdvisorMobileNumber;
    }
}
