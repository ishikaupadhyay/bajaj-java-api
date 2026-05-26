package com.bajaj.service;

import com.bajaj.dto.RequestDTO;
import com.bajaj.dto.ResponseDTO;

public interface BFHLService {

    ResponseDTO processData(RequestDTO requestDTO);
}
