package com.voting.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.entity.Candidate;
import com.voting.entity.Vote;
import com.voting.exception.ResourceNotFoundException;
import com.voting.repository.CandidateRepository;

@Service
public class CandidateService {

	@Autowired
	private CandidateRepository candidateRepository;

	public Candidate addCandidate(Candidate candidate) {
		return candidateRepository.save(candidate);
	}

	public List<Candidate> getAllCandidate() {
		return candidateRepository.findAll();
	}

	public Candidate getCandidateById(Long id) {
		Candidate candidate = candidateRepository.findById(id).orElse(null);
		if (candidate == null) {
			throw new ResourceNotFoundException("candidate with id:: " + id + " not found");
		}
		return candidate;
	}

	public Candidate UpdateCandidate(Long id, Candidate updatedCandidate) {
		Candidate candidate = getCandidateById(id);
		if (updatedCandidate.getName() != null) {
			candidate.setName(updatedCandidate.getName());
		}

		if (updatedCandidate.getParty() != null) {
			candidate.setParty(updatedCandidate.getParty());
		}

		return candidateRepository.save(candidate);
	}

	public void deleteCandidate(Long id) {
		Candidate candidate = getCandidateById(id);
		List<Vote> votes = candidate.getVote();
		for (Vote v : votes) {
			v.setCandidate(null);
		}
		candidate.getVote().clear();
		candidateRepository.delete(candidate);
	}

}
