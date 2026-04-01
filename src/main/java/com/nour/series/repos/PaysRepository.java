package com.nour.series.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nour.series.entites.Pays;

public interface PaysRepository extends JpaRepository<Pays, Long> {
}
