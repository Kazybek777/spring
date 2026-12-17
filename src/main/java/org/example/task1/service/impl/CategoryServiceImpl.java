package org.example.task1.service.impl;

import org.example.task1.dto.CategoryDto;
import org.example.task1.entity.Category;
import org.example.task1.mapper.CategoryMapper;
import org.example.task1.repository.CategoryRepository;
import org.example.task1.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    public CategoryServiceImpl(CategoryRepository repository, CategoryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CategoryDto create(CategoryDto categoryDto) {
        Category category = mapper.toEntity(categoryDto);
        Category savedCategory = repository.save(category);
        return mapper.toDto(savedCategory);
    }

    @Override
    public List<CategoryDto> getAll() {
        List<Category> categories = repository.findAll();
        return mapper.toDtoList(categories);
    }

    @Override
    public CategoryDto getById(Long id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return mapper.toDto(category);
    }

    @Override
    public CategoryDto update(Long id, CategoryDto categoryDto) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setName(categoryDto.getName());
        category.setDescription(categoryDto.getDescription());
        Category updatedCategory = repository.save(category);
        return mapper.toDto(updatedCategory);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Category not found");
        }
        repository.deleteById(id);
    }
}
