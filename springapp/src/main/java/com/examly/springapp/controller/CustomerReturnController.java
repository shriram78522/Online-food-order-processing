package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;
import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {
    
    @Autowired
    private CustomerReturnService customerReturnService;
    
    @PostMapping
    public ResponseEntity<CustomerReturn> createCustomerReturn(@RequestBody CustomerReturn customerReturn) {
        CustomerReturn saved = customerReturnService.save(customerReturn);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
        List<CustomerReturn> returns = customerReturnService.findAll();
        return ResponseEntity.ok(returns);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getCustomerReturn(@PathVariable Long id) {
        CustomerReturn customerReturn = customerReturnService.findById(id);
        if (customerReturn != null) {
            return ResponseEntity.ok(customerReturn);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerReturn> updateCustomerReturn(@PathVariable Long id, @RequestBody CustomerReturn customerReturn) {
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerReturn(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}