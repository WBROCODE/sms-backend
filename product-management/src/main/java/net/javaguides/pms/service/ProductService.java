package net.javaguides.pms.service;

import net.javaguides.pms.dto.ProductDto;

import java.util.List;

// service layer, business logic is in the impl class
public interface ProductService {

    // create new product
    ProductDto createProduct(ProductDto productDto);

    // get one product by id
    ProductDto getProductById(Long productId);

    // get all products
    List<ProductDto> getAllProducts();

    // update product by id
    ProductDto updateProduct(Long productId, ProductDto updatedProduct);

    // delete product by id
    void deleteProduct(Long productId);
}
