package com.inn.cafe.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inn.cafe.Entity.Bill;
import com.inn.cafe.Repository.BillRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public Bill createBill(Bill bill) {
        return billRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Optional<Bill> getBillById(Long billId) {
        return billRepository.findById(billId);
    }

    public List<Bill> getBillsByPaymentStatus(String paymentStatus) {
        return billRepository.findByPaymentStatus(paymentStatus);
    }

    public List<Bill> getBillsByPaymentMethod(String paymentMethod) {
        return billRepository.findByPaymentMethod(paymentMethod);
    }

    public Bill updateBill(Long billId, Bill billDetails) {
        return billRepository.findById(billId).map(bill -> {
            bill.setOrderId(billDetails.getOrderId());
            bill.setTotalAmount(billDetails.getTotalAmount());
            bill.setPaymentStatus(billDetails.getPaymentStatus());
            bill.setPaymentMethod(billDetails.getPaymentMethod());
            return billRepository.save(bill);
        }).orElseThrow(() -> new RuntimeException("Bill not found"));
    }

    public void deleteBill(Long billId) {
        billRepository.deleteById(billId);
    }
}
