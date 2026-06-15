package com.lcwc.electronic.store.controllers;


import com.lcwc.electronic.store.dtos.ApiResponseMessage;
import com.lcwc.electronic.store.dtos.CategoryDto;
import com.lcwc.electronic.store.dtos.PageableResponse;
import com.lcwc.electronic.store.servies.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {

@Autowired
    private CategoryService categoryService;

    //create
    @PostMapping
    public ResponseEntity<CategoryDto> createCategory( @Valid @RequestBody CategoryDto categoryDto) {
        // call service to save object
        CategoryDto categoryDto1 = categoryService.create(categoryDto);
        return new ResponseEntity<>(categoryDto1, HttpStatus.CREATED);

    }
    //update
    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryDto> updaterCategory(
            @PathVariable String categoryId,
            @RequestBody CategoryDto categoryDto) {
        // call service to save object
        CategoryDto updateCategory = categoryService.update(categoryDto,categoryId);
        return new ResponseEntity<>(updateCategory, HttpStatus.OK);

    }

    //delete
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<ApiResponseMessage> deleteCategory(@PathVariable String categoryId){
       categoryService.delete(categoryId);
        ApiResponseMessage responseMessage = ApiResponseMessage.builder().message("Category is deleted successfully !!").status(HttpStatus.OK).success(true).build();
        return  new ResponseEntity<>(responseMessage,HttpStatus.OK);
    }

    //get all
    @GetMapping
    public ResponseEntity<PageableResponse<CategoryDto>> getALL(@RequestParam(value = "pageNumber",defaultValue = "0",required = false) int pageNumber,
                                                                  @RequestParam(value = "pageSize",defaultValue = "10",required = false) int pageSize,
                                                                  @RequestParam(value = "sortBy",defaultValue = "title",required = false) String sortBy,
                                                                  @RequestParam(value = "sortDir",defaultValue = "asc",required = false) String sortDir){

       PageableResponse<CategoryDto> pageableResponse= categoryService.getAll(pageNumber,pageSize,sortBy,sortDir);
       return new ResponseEntity<>(pageableResponse,HttpStatus.OK);
    }


    //get single
    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryDto> getSingle(@PathVariable String categoryId){
        CategoryDto categoryDto= categoryService.get(categoryId);
        return ResponseEntity.ok(categoryDto);
    }




}
