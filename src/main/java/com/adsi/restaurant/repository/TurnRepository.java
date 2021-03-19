package com.adsi.restaurant.repository;

import com.adsi.restaurant.domain.Turn;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TurnRepository extends JpaRepository<Turn, Integer> {
    Optional<Turn> findByName(String name);
}
