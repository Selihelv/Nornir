package com.selihelv.nornir.model;

import com.selihelv.nornir.enums.PositionEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpreadPosition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "spread_type_id")
    private SpreadType spreadType;

    private Integer positionOrder;

    @Enumerated(EnumType.STRING)
    private PositionEnum position;
}
