package com.final_year.final_year.controller;

import com.final_year.final_year.DTO.ExpenseDto;
import com.final_year.final_year.Response.Apiresponse;
import com.final_year.final_year.Response.ResponseBuilder;
import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/create")
    public ResponseEntity<Apiresponse<Expense>> create(@RequestBody ExpenseDto expenseDto) {
        Expense expense = expenseService.create(expenseDto);

        if (expense == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null, 404, "Not Created", false));
        }

        return ResponseEntity.status(201)
                .body(ResponseBuilder.buildresponse(expense, 201, "Created Successfully", true));
    }

    @GetMapping("/group/{id}")
    public ResponseEntity<Apiresponse<List<Expense>>> getExpenseByGroupId(@PathVariable long id) {
        List<Expense> list = expenseService.getexpensebygroupId(id);

        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(list, 200, "Fetched Successfully", true)
        );
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<Apiresponse<Expense>> getExpenseByUserId(@PathVariable long id) {
        Expense expense = expenseService.readById(id);

        if (expense == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null, 404, "Not Found", false));
        }

        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(expense, 200, "Fetched Successfully", true)
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Apiresponse<Boolean>> delete(@PathVariable Long id) {
        boolean isDeleted = expenseService.deleteExpense(id);

        if (!isDeleted) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(false, 404, "Delete Failed", false));
        }

        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(true, 200, "Deleted Successfully", true)
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Apiresponse<Expense>> update(@PathVariable Long id,
                                                       @RequestBody ExpenseDto expenseDto) {
        expenseDto.setId(id);
        Expense updated = expenseService.update(expenseDto);

        if (updated == null) {
            return ResponseEntity.status(404)
                    .body(ResponseBuilder.buildresponse(null, 404, "Update Failed", false));
        }

        return ResponseEntity.ok(
                ResponseBuilder.buildresponse(updated, 200, "Updated Successfully", true)
        );
    }
}