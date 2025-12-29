package com.examly.springapp.controller;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService grievanceCategoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addGrievanceCategory(@RequestBody GrievanceCategory category) {
        GrievanceCategory saved = grievanceCategoryService.addGrievanceCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllGrievanceCategories() {
        List<GrievanceCategory> list = grievanceCategoryService.getAllGrievanceCategories();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(@PathVariable Long id) {
        GrievanceCategory category = grievanceCategoryService.getGrievanceCategoryById(id);
        if (category == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategory(
            @PathVariable Long id,
            @RequestBody GrievanceCategory category) {
        GrievanceCategory updated = grievanceCategoryService.updateGrievanceCategory(id, category);
        if (updated == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategories(@PathVariable String keyword) {
        List<GrievanceCategory> list = grievanceCategoryService.searchGrievanceCategories(keyword);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
