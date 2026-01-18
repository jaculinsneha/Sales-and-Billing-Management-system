package springboot.springbootCustomerProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
int customer_id;
String customer_name;
String customer_address;
String customer_place;
public Customer(int customer_id, String customer_name, String customer_address, String customer_place) {
	super();
	this.customer_id = customer_id;
	this.customer_name = customer_name;
	this.customer_address = customer_address;
	this.customer_place = customer_place;
}
public Customer(String customer_name, String customer_address, String customer_place) {
	super();
	this.customer_name = customer_name;
	this.customer_address = customer_address;
	this.customer_place = customer_place;
}
public int getCustomer_id() {
	return customer_id;
}
public void setCustomer_id(int customer_id) {
	this.customer_id = customer_id;
}
public String getCustomer_name() {
	return customer_name;
}
public void setCustomer_name(String customer_name) {
	this.customer_name = customer_name;
}
public String getCustomer_address() {
	return customer_address;
}
public void setCustomer_address(String customer_address) {
	this.customer_address = customer_address;
}
public String getCustomer_place() {
	return customer_place;
}
public void setCustomer_place(String customer_place) {
	this.customer_place = customer_place;
}
@Override
public String toString() {
	return "Customer [customer_id=" + customer_id + ", customer_name=" + customer_name + ", customer_address="
			+ customer_address + ", customer_place=" + customer_place + "]";
}
public Customer() {
	super();
}

}
