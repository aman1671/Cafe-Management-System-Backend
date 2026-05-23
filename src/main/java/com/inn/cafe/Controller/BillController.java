package com.inn.cafe.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inn.cafe.Entity.Bill;
import com.inn.cafe.Service.BillService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin("http://localhost:4200/")
public class BillController {

    @Autowired
    private BillService billService;
    
    @PostMapping("/create")
    public Bill createBill(@RequestBody Bill bill) {
    	 return billService.createBill(bill);
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bill> getBillById(@PathVariable Long id) {
        Optional<Bill> bill = billService.getBillById(id);
        return bill.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public List<Bill> getBillsByPaymentStatus(@PathVariable String status) {
        return billService.getBillsByPaymentStatus(status);
    }

    @GetMapping("/method/{method}")
    public List<Bill> getBillsByPaymentMethod(@PathVariable String method) {
        return billService.getBillsByPaymentMethod(method);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bill> updateBill(@PathVariable Long id, @RequestBody Bill billDetails) {
        return ResponseEntity.ok(billService.updateBill(id, billDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }
}

