package com.selihelv.nornir.repository;


import com.selihelv.nornir.model.SpreadPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpreadPositionRepository extends JpaRepository<SpreadPosition, Long> {

    List<SpreadPosition> findBySpreadTypeCodeOrderByPositionOrderAsc(String code);

}
