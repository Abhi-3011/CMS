
package com.example.candidates.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.candidates.entity.Candidate;

@Repository
public interface CandidateRepository extends
        JpaRepository<Candidate, Long>,
        JpaSpecificationExecutor<Candidate> {

    List<Candidate>
    findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);

    Optional<Candidate> findByEmail(String email);

    boolean existsByEmail(String email);
}
