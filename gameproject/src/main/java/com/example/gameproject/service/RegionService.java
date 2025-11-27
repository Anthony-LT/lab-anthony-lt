package com.example.gameproject.service;

import com.example.gameproject.model.Region;
import com.example.gameproject.repository.RegionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegionService {

    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    public List<Region> getAllRegions() {
        return regionRepository.findAll();
    }

    public Optional<Region> getRegionById(Long id) {
        return regionRepository.findById(id);
    }

    public Region addRegion(Region region) {
        return regionRepository.save(region);
    }

    public Region updateRegion(Long id, Region updatedRegion) {
        return regionRepository.findById(id).map(existing -> {
            existing.setName(updatedRegion.getName());
            existing.setDescription(updatedRegion.getDescription());
            return regionRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Region not found"));
    }

    public void deleteRegion(Long id) {
        regionRepository.deleteById(id);
    }
}
