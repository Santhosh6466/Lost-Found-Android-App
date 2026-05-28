package com.lostfound.backend.repository;

import com.lostfound.backend.model.Claim;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ClaimRepository
        extends MongoRepository<Claim, String> {

    List<Claim> findByOwnerId(String ownerId);

    List<Claim> findByFounderId(String founderId);
}