package com.final_year.final_year.controller;

import com.final_year.final_year.Response.Apiresponse;
import com.final_year.final_year.Response.ResponseBuilder;
import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.entity.ExpenseSplit;
import com.final_year.final_year.service.ExpenseSplitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense-split")
public class ExpenseSplitController {
    @Autowired
    public ExpenseSplitService expenseSplitService;
    @PostMapping("/create")
    public ResponseEntity<Apiresponse<ExpenseSplit>> createSplits(@RequestBody Expense expense) {
        ExpenseSplit split = expenseSplitService.createSplits(expense);
        if (split == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null,404,"Not Create",true));
        }
        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(split,201,"Create",true));
    }
    }
