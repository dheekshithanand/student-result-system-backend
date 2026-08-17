package com.deekshitha.studentresultsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deekshitha.studentresultsystem.entity.Marks;
import com.deekshitha.studentresultsystem.entity.Student;
import com.deekshitha.studentresultsystem.entity.Subject;
import com.deekshitha.studentresultsystem.repository.MarksRepository;
import com.deekshitha.studentresultsystem.repository.StudentRepository;
import com.deekshitha.studentresultsystem.repository.SubjectRepository;

@RestController
@RequestMapping("/api/marks")
public class MarksController {

    @Autowired private MarksRepository marksRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private SubjectRepository subjectRepository;

    public static class MarksEntryDTO {
        public Long studentId;
        public Integer subjectId;
        public int marksObtained;
    }

    @GetMapping
    public List<Marks> getAllMarks() { return marksRepository.findAll(); }

    @GetMapping("/student/{studentId}")
    public List<Marks> getMarksByStudent(@PathVariable Long studentId) { return marksRepository.findByStudentId(studentId); }

    @PostMapping
    public ResponseEntity<?> addMarks(@RequestBody MarksEntryDTO dto) {
        Student student = studentRepository.findById(dto.studentId).orElse(null);
        Subject subject = subjectRepository.findById(dto.subjectId).orElse(null);
        if (student == null || subject == null) return ResponseEntity.badRequest().body("Invalid student or subject");
        Marks marks = new Marks();
        marks.setStudent(student);
        marks.setSubject(subject);
        marks.setMarksObtained(dto.marksObtained);
        Marks saved = marksRepository.save(marks);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMarks(@PathVariable Long id) {
        if (!marksRepository.existsById(id)) return ResponseEntity.notFound().build();
        marksRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}