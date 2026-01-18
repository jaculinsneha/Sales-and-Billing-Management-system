package springboot.springbootCustomerProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Item {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
int item_id;
String item_name;
int manufacturing_date;
int expiry_date;
int tax;
int discount;
int price;
public int getItem_id() {
	return item_id;
}
public void setItem_id(int item_id) {
	this.item_id = item_id;
}
public String getItem_name() {
	return item_name;
}
public void setItem_name(String item_name) {
	this.item_name = item_name;
}
public int getManufacturing_date() {
	return manufacturing_date;
}
public void setManufacturing_date(int manufacturing_date) {
	this.manufacturing_date = manufacturing_date;
}
public int getExpiry_date() {
	return expiry_date;
}
public void setExpiry_date(int expiry_date) {
	this.expiry_date = expiry_date;
}
public int getTax() {
	return tax;
}
public void setTax(int tax) {
	this.tax = tax;
}
public int getDiscount() {
	return discount;
}
public void setDiscount(int discount) {
	this.discount = discount;
}
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
public Item(int item_id, String item_name, int manufacturing_date, int expiry_date, int tax, int discount, int price) {
	super();
	this.item_id = item_id;
	this.item_name = item_name;
	this.manufacturing_date = manufacturing_date;
	this.expiry_date = expiry_date;
	this.tax = tax;
	this.discount = discount;
	this.price = price;
}
public Item(String item_name, int manufacturing_date, int expiry_date, int tax, int discount, int price) {
	super();
	this.item_name = item_name;
	this.manufacturing_date = manufacturing_date;
	this.expiry_date = expiry_date;
	this.tax = tax;
	this.discount = discount;
	this.price = price;
}
@Override
public String toString() {
	return "Item [item_id=" + item_id + ", item_name=" + item_name + ", manufacturing_date=" + manufacturing_date
			+ ", expiry_date=" + expiry_date + ", tax=" + tax + ", discount=" + discount + ", price=" + price + "]";
}
public Item() {
	super();
}

}
