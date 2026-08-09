package com.final_year.final_year.controller;

import com.final_year.final_year.DTO.SettlementDto;
import com.final_year.final_year.service.SettlementServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/settlement")
public class SettlementController {

        @Autowired
        private SettlementServiceImpl settlementService;

        @GetMapping("/{groupId}")
        public List<SettlementDto> settle(@PathVariable Long groupId) {
            return settlementService.settle(groupId);
        }
    }

