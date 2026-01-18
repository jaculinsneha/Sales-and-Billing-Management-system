package springboot.springbootCustomerProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.springbootCustomerProject.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Integer>{
}
