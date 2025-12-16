package com.jsp.customorderid.entity;

import org.hibernate.annotations.GenericGenerator;
import com.jsp.customorderid.config.OrderCustomID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="orderinfo")
public class Order {
	
	@Id
	@GeneratedValue(generator = "order_id")
	@GenericGenerator(name = "order_id", type = OrderCustomID.class)
	String id;
	double price; 
	String name;
	
	public Order() {
		// TODO Auto-generated constructor stub
	}

	public Order(double price, String name) {
		super();
		this.price = price;
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", price=" + price + ", name=" + name + "]";
	}
	
	

}
