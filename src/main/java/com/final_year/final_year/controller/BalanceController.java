package com.final_year.final_year.controller;

import com.final_year.final_year.Response.Apiresponse;
import com.final_year.final_year.Response.ResponseBuilder;
import com.final_year.final_year.service.BalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/balance")
public class BalanceController {
    @Autowired
    private BalanceService balanceService;

    @GetMapping("/group/{id}")
    public ResponseEntity<Apiresponse<Map<Long, Double>>> getBalance(@PathVariable Long id) {
        Map<Long , Double> m=balanceService.calculateBalance(id);
        if(m==null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Fetch",true));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(m,201,"Fetch",true));

    }
}
