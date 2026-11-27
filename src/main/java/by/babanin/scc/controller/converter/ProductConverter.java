package by.babanin.scc.controller.converter;

import by.babanin.scc.domain.Product;
import by.babanin.scc.domain.dto.ProductDto;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductConverter implements FormEntityConverter<ProductDto, Product> {

    @Override
    public Product convertToEntity(ProductDto productDto) {
        Product product = Product.builder()
                .id(productDto.getId())
                .name(productDto.getName())
                .cost(productDto.getMoneyCost())
                .quantity(productDto.getQuantity())
                .owners(productDto.getOwners())
                .build();
        return product;
    }

    @Override
    public List<Product> convertToEntityList(Collection<ProductDto> productDtos) {
        return convertToEntityStream(productDtos).collect(Collectors.toList());
    }

    @Override
    public Set<Product> convertToEntitySet(Collection<ProductDto> productDtos) {
        return convertToEntityStream(productDtos).collect(Collectors.toSet());
    }

    @Override
    public Stream<Product> convertToEntityStream(Collection<ProductDto> productDtos) {
        return productDtos.stream()
                .map(this::convertToEntity);
    }

    @Override
    public ProductDto convertToDto(Product product) {
        ProductDto productDto = ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .quantity(product.getQuantity())
                .cost(product.getCost())
                .owners(product.getOwners())
                .build();
        return productDto;
    }

    @Override
    public List<ProductDto> convertToDtoList(Collection<Product> products) {
        return convertToDtoStream(products).collect(Collectors.toList());
    }

    @Override
    public Set<ProductDto> convertToDtoSet(Collection<Product> products) {
        return convertToDtoStream(products).collect(Collectors.toSet());
    }

    @Override
    public Stream<ProductDto> convertToDtoStream(Collection<Product> products) {
        return products.stream()
                .map(this::convertToDto);
    }
}
