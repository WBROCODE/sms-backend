package net.javaguides.pms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// DTO, only transfer data, no JPA annotation here
public class ProductDto {

    private Long id;
    private String name;
    private String description;
    private double price;
    private int quantity;
}
