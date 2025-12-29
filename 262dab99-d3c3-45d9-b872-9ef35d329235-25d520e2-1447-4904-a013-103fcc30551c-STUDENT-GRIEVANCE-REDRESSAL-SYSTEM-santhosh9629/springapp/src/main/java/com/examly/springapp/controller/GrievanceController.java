package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    // POST – Create grievance (No body → 400 Bad Request)
    @PostMapping
    public ResponseEntity<?> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        Grievance saved = grievanceService.addGrievance(grievance);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET – Get all grievances (Empty → 204 No Content)
    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> list = grievanceService.getAllGrievances();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    // GET – Get grievance by id (Not found → 404)
    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        Grievance grievance = grievanceService.getGrievanceById(id);
        if (grievance == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grievance not found");
        }
        return ResponseEntity.ok().build();
    }

    // PUT – Update grievance
    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(
            @PathVariable Long id,
            @RequestBody Grievance grievance) {
        Grievance updated = grievanceService.updateGrievance(id, grievance);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE – Delete grievance
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.noContent().build();
    }
}
