package com.sejal.bfhlapi.service;

import java.util.Map;

import com.sejal.bfhlapi.dto.RequestDto;

public interface BfhlService {

    Map<String, Object> processData(RequestDto request,
                                    String requestId);

}