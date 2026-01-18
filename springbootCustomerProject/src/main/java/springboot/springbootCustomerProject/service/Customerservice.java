package springboot.springbootCustomerProject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.springbootCustomerProject.model.Customer;
import springboot.springbootCustomerProject.model.Item;
import springboot.springbootCustomerProject.repository.CutomerRepository;

@Service
public class Customerservice {

	 public double calculateTotal(Item item) {
//	        double taxAmount = item.getPrice() * item.getTax() / 100;
//	        double discountAmount = item.getPrice() * item.getDiscount() / 100;
//	        return item.getPrice() + taxAmount - discountAmount;
		 return item.getPrice()+item.getTax()+item.getDiscount();
	    }

}
