package com.lcwc.electronic.store.servies;

import com.lcwc.electronic.store.dtos.PageableResponse;
import com.lcwc.electronic.store.dtos.ProductDto;

public interface ProductService {

    //create
    ProductDto create(ProductDto productDto);

    //update
    ProductDto update(ProductDto productDto, String productID);

    //delete
    void delete(String productId);

     // get
    ProductDto get(String productId);

    //get all
    PageableResponse<ProductDto> getAll(int pageNumber, int pageSize, String sortBy,String sortDir);


    //get all live
    PageableResponse<ProductDto> getaAllLive(int pageNumber, int pageSize, String sortBy,String sortDir);


    //search product
    PageableResponse<ProductDto> searchByTitle(String subTitle, int pageNumber, int pageSize, String sortBy,String sortDir);


}
