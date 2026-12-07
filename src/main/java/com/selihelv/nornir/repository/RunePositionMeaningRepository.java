package com.selihelv.nornir.repository;


import com.selihelv.nornir.enums.PositionEnum;
import com.selihelv.nornir.model.Rune;
import com.selihelv.nornir.model.RunePositionMeaning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface RunePositionMeaningRepository extends JpaRepository<RunePositionMeaning, Long> {

    Optional<RunePositionMeaning> findByRuneAndPosition(Rune rune, PositionEnum position);
    List<RunePositionMeaning> findByRune(Rune rune);
}
