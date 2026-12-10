package kh.edu.istad.m2restapi.mapper;

import kh.edu.istad.m2restapi.dto.ProductResponse;
import kh.edu.istad.m2restapi.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse mapProductToProductResponse(Product product);
}
