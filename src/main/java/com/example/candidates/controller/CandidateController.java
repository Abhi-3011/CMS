
package com.example.candidates.controller;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.candidates.entity.Candidate;
import com.example.candidates.service.CandidateService;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(
            @Valid @RequestBody Candidate candidate) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(candidateService.createCandidate(candidate));
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        return ResponseEntity.ok(candidateService.getAllCandidates());
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Candidate>> getCandidates(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be >= 0 and size must be between 1 and 100");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                candidateService.getCandidates(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(
            @PathVariable Long id) {

        return ResponseEntity.ok(candidateService.getCandidateById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody Candidate updatedCandidate) {

        return ResponseEntity.ok(
                candidateService.updateCandidate(id, updatedCandidate));
    }

    @PatchMapping("/{id}/experience")
    public ResponseEntity<Candidate> updateCandidateExperience(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {

        Integer experienceYears = request.get("experienceYears");

        return ResponseEntity.ok(
                candidateService.updateCandidateExperience(
                        id, experienceYears));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {

        candidateService.deleteCandidate(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Candidate>> searchCandidates(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                candidateService.searchCandidates(keyword));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Candidate>> filterCandidates(
            @RequestParam(required = false) String skills,
            @RequestParam(required = false) Integer experience,
            @RequestParam(required = false) String company) {

        return ResponseEntity.ok(
                candidateService.filterCandidates(
                        skills, experience, company));
    }

    @GetMapping("/filter/page")
    public ResponseEntity<Page<Candidate>> filterCandidatesWithPagination(
            @RequestParam(required = false) String skills,
            @RequestParam(required = false) Integer experience,
            @RequestParam(required = false) String company,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be >= 0 and size must be between 1 and 100");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                candidateService.filterCandidates(
                        skills, experience, company, pageable));
    }
}
