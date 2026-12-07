package com.selihelv.nornir.repository;

import com.selihelv.nornir.model.Rune;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RuneRepository extends JpaRepository<Rune, Long> {

    Optional<Rune> findByNameIgnoreCase(String name);

}
