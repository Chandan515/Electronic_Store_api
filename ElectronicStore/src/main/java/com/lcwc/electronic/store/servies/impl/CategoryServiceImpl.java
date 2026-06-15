package com.lcwc.electronic.store.servies.impl;
import com.lcwc.electronic.store.dtos.CategoryDto;
import com.lcwc.electronic.store.dtos.PageableResponse;
import com.lcwc.electronic.store.entities.Category;
import com.lcwc.electronic.store.execeptions.ResourceNotFoundException;
import com.lcwc.electronic.store.repositories.CategoryRepository;
import com.lcwc.electronic.store.servies.CategoryService;
//import lombok.experimental.Helper;
import com.lcwc.electronic.store.helper.Helper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.util.UUID;


@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public CategoryDto create(CategoryDto categoryDto) {
        //creating categoryId:randomly
        String categoryId = UUID.randomUUID().toString();
        categoryDto.setCategoryId(categoryId);

       Category category= mapper.map(categoryDto, Category.class);
        Category savedCategory = categoryRepository.save(category);

        return mapper.map(savedCategory,CategoryDto.class);
    }

    @Override
    public CategoryDto update(CategoryDto categoryDto, String categroyId) {

       //get category of given id
        Category category = categoryRepository.findById(categroyId).orElseThrow(() -> new ResourceNotFoundException("Category not found given id !!"));
        //update category details

        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        category.setCoverImage(categoryDto.getCoverImage());
        Category updatedCategory = categoryRepository.save(category);
        return mapper.map(updatedCategory,CategoryDto.class);
    }

    @Override
    public void delete(String categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category not found given id !!"));
        categoryRepository.delete(category);

    }

    @Override
    public PageableResponse<CategoryDto> getAll(int pageNumber, int pageSize, String sortBy,String  sortDir) {
Pageable pageable = PageRequest.of(pageNumber,pageSize );

     Page<Category> page =categoryRepository.findAll(pageable);
//        Helper.(page, CategoryDto.class);

        return Helper.getPageableResponse(page, CategoryDto.class);
    }

    @Override
    public CategoryDto get(String categoryId) {
        return null;
    }
}
