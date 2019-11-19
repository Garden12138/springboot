package com.garden.core.activiti.base;


import lombok.Data;

@Data
public class BaseResponse {

    private int status;
    private String desc;

    public BaseResponse() {
    }

    public BaseResponse(int status) {
        this.setStatus(status);
    }

    public BaseResponse(String message) {
        this.setStatus(200);
        this.setDesc(message);
    }

    public BaseResponse(int status, String message) {
        this.setStatus(status);
        this.setDesc(message);
    }

}
