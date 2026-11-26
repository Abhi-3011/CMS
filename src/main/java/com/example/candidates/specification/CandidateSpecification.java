
package com.example.candidates.specification;

import org.springframework.data.jpa.domain.Specification;

import com.example.candidates.entity.Candidate;

public class CandidateSpecification {

    public static Specification<Candidate> hasSkills(String skills) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("skills")),
                        "%" + skills.toLowerCase() + "%");
    }

    public static Specification<Candidate> hasMinimumExperience(
            Integer experience) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(
                        root.get("experienceYears"), experience);
    }

    public static Specification<Candidate> hasCompany(String company) {
        return (root, query, cb) ->
                cb.like(cb.lower(root.get("currentCompany")),
                        "%" + company.toLowerCase() + "%");
    }
}
