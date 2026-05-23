package com.inn.cafe.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inn.cafe.Entity.Bill;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    List<Bill> findByPaymentStatus(String paymentStatus);
    List<Bill> findByPaymentMethod(String paymentMethod);
}
