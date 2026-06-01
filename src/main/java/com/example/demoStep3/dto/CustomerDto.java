package com.example.demoStep3.dto;

public class CustomerDto {

    private int custid;
    private String name;

    public CustomerDto() {
    }

    public CustomerDto(int custid, String name) {
        this.custid = custid;
        this.name = name;
    }

    public int getCustid() {
        return custid;
    }

    public void setCustid(int custid) {
        this.custid = custid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}