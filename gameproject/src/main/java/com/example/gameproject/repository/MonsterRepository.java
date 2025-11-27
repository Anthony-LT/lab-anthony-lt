package com.example.gameproject.repository;

import com.example.gameproject.model.Monster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonsterRepository extends JpaRepository<Monster, Long> {
    List<Monster> findByRegionName(String regionName);
    Monster findByName(String name);
}