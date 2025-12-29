package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {
    
    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;
    
    @Override
    public GrievanceCategory addGrievanceCategory(GrievanceCategory category) {
        return grievanceCategoryRepository.save(category);
    }
    
    @Override
    public List<GrievanceCategory> getAllGrievanceCategories() {
        return grievanceCategoryRepository.findAll();
    }
    
    @Override
    public GrievanceCategory getGrievanceCategoryById(Long id) {
        Optional<GrievanceCategory> opt = grievanceCategoryRepository.findById(id);
        return opt.orElse(null);
    }
    
    @Override
    public GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category) {
        Optional<GrievanceCategory> opt = grievanceCategoryRepository.findById(id);
        if (opt.isPresent()) {
            GrievanceCategory existing = opt.get();
            existing.setCategoryName(category.getCategoryName());
            existing.setDescription(category.getDescription());
            return grievanceCategoryRepository.save(existing);
        }
        return null;
    }
    
    @Override
    public List<GrievanceCategory> searchGrievanceCategories(String keyword) {
        return grievanceCategoryRepository.findByCategoryNameContaining(keyword);
    }
}
