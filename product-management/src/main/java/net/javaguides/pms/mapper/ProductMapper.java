package net.javaguides.pms.mapper;

import net.javaguides.pms.dto.ProductDto;
import net.javaguides.pms.entity.Product;

// change Entity to DTO and back, by hand, no library
public class ProductMapper {

    public static ProductDto mapToProductDto(Product product) {
        return new ProductDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    public static Product mapToProduct(ProductDto productDto) {
        return new Product(
                productDto.getId(),
                productDto.getName(),
                productDto.getDescription(),
                productDto.getPrice(),
                productDto.getQuantity()
        );
    }
}
