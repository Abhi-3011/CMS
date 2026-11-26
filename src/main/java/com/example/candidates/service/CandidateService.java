
package com.example.candidates.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.candidates.entity.Candidate;
import com.example.candidates.exception.ResourceNotFoundException;
import com.example.candidates.repository.CandidateRepository;
import com.example.candidates.specification.CandidateSpecification;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public Candidate createCandidate(Candidate candidate) {

        if (candidateRepository.existsByEmail(candidate.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Page<Candidate> getCandidates(Pageable pageable) {
        return candidateRepository.findAll(pageable);
    }

    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate not found with ID: " + id));
    }

    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {

        Candidate existingCandidate = getCandidateById(id);

        if (!existingCandidate.getEmail().equalsIgnoreCase(
                updatedCandidate.getEmail())
                && candidateRepository.existsByEmail(
                        updatedCandidate.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        existingCandidate.setFirstName(updatedCandidate.getFirstName());
        existingCandidate.setLastName(updatedCandidate.getLastName());
        existingCandidate.setEmail(updatedCandidate.getEmail());
        existingCandidate.setPhone(updatedCandidate.getPhone());
        existingCandidate.setSkills(updatedCandidate.getSkills());
        existingCandidate.setExperienceYears(
                updatedCandidate.getExperienceYears());
        existingCandidate.setCurrentCompany(
                updatedCandidate.getCurrentCompany());

        return candidateRepository.save(existingCandidate);
    }

    @Transactional
    public Candidate updateCandidateExperience(
            Long id, Integer experienceYears) {

        if (experienceYears == null || experienceYears < 0) {
            throw new IllegalArgumentException(
                    "Experience must be zero or greater");
        }

        Candidate candidate = getCandidateById(id);
        candidate.setExperienceYears(experienceYears);

        return candidateRepository.save(candidate);
    }

    public void deleteCandidate(Long id) {
        Candidate candidate = getCandidateById(id);
        candidateRepository.delete(candidate);
    }

    public List<Candidate> searchCandidates(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getAllCandidates();
        }

        return candidateRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        keyword.trim(), keyword.trim());
    }

    public List<Candidate> filterCandidates(
            String skills,
            Integer experience,
            String company) {

        Specification<Candidate> specification =
                Specification.unrestricted();

        if (skills != null && !skills.isBlank()) {
            specification = specification.and(
                    CandidateSpecification.hasSkills(skills.trim()));
        }

        if (experience != null) {
            specification = specification.and(
                    CandidateSpecification.hasMinimumExperience(experience));
        }

        if (company != null && !company.isBlank()) {
            specification = specification.and(
                    CandidateSpecification.hasCompany(company.trim()));
        }

        return candidateRepository.findAll(specification);
    }

    public Page<Candidate> filterCandidates(
            String skills,
            Integer experience,
            String company,
            Pageable pageable) {

        Specification<Candidate> specification =
                Specification.unrestricted();

        if (skills != null && !skills.isBlank()) {
            specification = specification.and(
                    CandidateSpecification.hasSkills(skills.trim()));
        }

        if (experience != null) {
            specification = specification.and(
                    CandidateSpecification.hasMinimumExperience(experience));
        }

        if (company != null && !company.isBlank()) {
            specification = specification.and(
                    CandidateSpecification.hasCompany(company.trim()));
        }

        return candidateRepository.findAll(specification, pageable);
    }
}
