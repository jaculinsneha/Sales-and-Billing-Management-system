package springboot.springbootCustomerProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.springbootCustomerProject.model.Sales;

@Repository
public interface SalesRepository extends JpaRepository<Sales, Integer>{
}
