package com.example.weather.service;

import com.example.weather.model.PincodeLocation;
import com.example.weather.repository.PincodeLocationRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PincodeLocationService {

    private final PincodeLocationRepository repository;

    public PincodeLocationService(PincodeLocationRepository repository) {
        this.repository = repository;
    }

    public PincodeLocation save(PincodeLocation location) {
        return repository.save(location);
    }

    public Optional<PincodeLocation> findByPincode(String pincode) {
        return repository.findByPincode(pincode);
    }
}
