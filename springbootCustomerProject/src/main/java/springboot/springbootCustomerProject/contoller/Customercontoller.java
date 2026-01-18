package springboot.springbootCustomerProject.contoller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import springboot.springbootCustomerProject.model.Customer;
import springboot.springbootCustomerProject.model.Item;
import springboot.springbootCustomerProject.model.Sales;
import springboot.springbootCustomerProject.repository.CutomerRepository;
import springboot.springbootCustomerProject.repository.ItemRepository;
import springboot.springbootCustomerProject.repository.SalesRepository;
import springboot.springbootCustomerProject.service.Customerservice;

@Controller
public class Customercontoller {
	@Autowired
public Customerservice service;
	@Autowired
	public CutomerRepository cusrepo;
	@Autowired
	public ItemRepository itemrepo;
	@Autowired
	public SalesRepository salesrepo;
	@GetMapping("/select")
	public String select(Model model) {
		model.addAttribute("customer",cusrepo.findAll());
		model.addAttribute("item",itemrepo.findAll());
		return "select";
		
	}
	@PostMapping("/details")
    public String details(@RequestParam int customer_id,
                          @RequestParam int item_id,
                          Model model) {

        Customer customer = cusrepo.findById(customer_id).get();
        Item item = itemrepo.findById(item_id).get();

        double total = service.calculateTotal(item);

        model.addAttribute("customer", customer);
        model.addAttribute("item", item);
        model.addAttribute("total", total);

        return "salesdetails";
    }
	@PostMapping("/save")
    public String save(@RequestParam int customer_id,
                       @RequestParam int item_id) {

        Customer customer = cusrepo.findById(customer_id).get();
        Item item = itemrepo.findById(item_id).get();

        Sales sale = new Sales();
        sale.setCustomer(customer);
        sale.setItem(item);
        sale.setTotal(service.calculateTotal(item));
        sale.setDate(LocalDate.now());

        salesrepo.save(sale);
        return "redirect:/sales";
    }
	 @GetMapping("/sales")
	    public String list(Model model) {
	        model.addAttribute("sales", salesrepo.findAll());
	        return "saleslist";
	    }
}
