package com.sejal.bfhlapi.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class RequestDto {

    @NotNull(message = "Data cannot be null")
    private List<String> data;

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}