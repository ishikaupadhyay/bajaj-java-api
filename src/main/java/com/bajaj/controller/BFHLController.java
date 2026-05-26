package com.bajaj.controller;

import com.bajaj.dto.RequestDTO;
import com.bajaj.dto.ResponseDTO;
import com.bajaj.service.BFHLService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BFHLController {

    private final BFHLService bfhlService;

    public BFHLController(BFHLService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping("/bfhl")
    public ResponseEntity<ResponseDTO> processData(@RequestBody RequestDTO requestDTO) {
        ResponseDTO response = bfhlService.processData(requestDTO);
        return ResponseEntity.ok(response);
    }
}
