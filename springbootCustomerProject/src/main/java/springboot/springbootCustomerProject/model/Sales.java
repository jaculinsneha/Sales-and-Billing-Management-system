package springboot.springbootCustomerProject.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Sales {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
int sales_id;
double total;
LocalDate date;
@ManyToOne
Customer customer;
@ManyToOne
Item item;
public int getSales_id() {
	return sales_id;
}
public void setSales_id(int sales_id) {
	this.sales_id = sales_id;
}
public double getTotal() {
	return total;
}
public void setTotal(double d) {
	this.total = d;
}
public LocalDate getDate() {
	return date;
}
public void setDate(LocalDate localDate) {
	this.date = localDate;
}
public Customer getCustomer() {
	return customer;
}
public void setCustomer(Customer customer) {
	this.customer = customer;
}
public Item getItem() {
	return item;
}
public void setItem(Item item) {
	this.item = item;
}
@Override
public String toString() {
	return "Sales [sales_id=" + sales_id + ", total=" + total + ", date=" + date + ", customer=" + customer + ", item="
			+ item + "]";
}
public Sales(int sales_id, double total, LocalDate date, Customer customer, Item item) {
	super();
	this.sales_id = sales_id;
	this.total = total;
	this.date = date;
	this.customer = customer;
	this.item = item;
}
public Sales(double total, LocalDate date, Customer customer, Item item) {
	super();
	this.total = total;
	this.date = date;
	this.customer = customer;
	this.item = item;
}
public Sales() {
	super();
}

}
