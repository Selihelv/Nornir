package com.selihelv.nornir.repository;

import com.selihelv.nornir.model.SpreadType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpreadTypeRepository extends JpaRepository<SpreadType, Long> {

    Optional<SpreadType> findByCode(String code);
}
