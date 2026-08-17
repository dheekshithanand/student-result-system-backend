package com.deekshitha.studentresultsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deekshitha.studentresultsystem.entity.Subject;
import com.deekshitha.studentresultsystem.repository.SubjectRepository;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    @Autowired private SubjectRepository subjectRepository;

    @GetMapping
    public List<Subject> getAllSubjects() { return subjectRepository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Subject> getSubject(@PathVariable Integer id) {
        return subjectRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Subject createSubject(@RequestBody Subject subject) { return subjectRepository.save(subject); }

    @PutMapping("/{id}")
    public ResponseEntity<Subject> updateSubject(@PathVariable Integer id, @RequestBody Subject subject) {
        return subjectRepository.findById(id).map(existing -> {
            existing.setCode(subject.getCode());
            existing.setName(subject.getName());
            existing.setMaxMarks(subject.getMaxMarks());
            existing.setPassingMarks(subject.getPassingMarks());
            return ResponseEntity.ok(subjectRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public String deleteSubject(@PathVariable Integer id) {
        if (subjectRepository.existsById(id)) {
            subjectRepository.deleteById(id);
            return "Subject deleted successfully";
        }
        return "Subject not found";
    }
}