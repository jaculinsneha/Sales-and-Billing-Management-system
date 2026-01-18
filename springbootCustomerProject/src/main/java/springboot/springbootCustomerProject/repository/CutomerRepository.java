package springboot.springbootCustomerProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.springbootCustomerProject.model.Customer;

@Repository
public interface CutomerRepository extends JpaRepository<Customer,Integer> {

}
