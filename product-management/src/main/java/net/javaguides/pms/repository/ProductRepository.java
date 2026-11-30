package net.javaguides.pms.repository;

import net.javaguides.pms.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already has save, findById, findAll, deleteById
// no @Repository here, Spring already knows it
public interface ProductRepository extends JpaRepository<Product, Long> {

}
