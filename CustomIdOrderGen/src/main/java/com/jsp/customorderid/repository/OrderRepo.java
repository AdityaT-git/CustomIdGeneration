package com.jsp.customorderid.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.customorderid.entity.Order;

public interface OrderRepo extends JpaRepository<Order, String>{

}
