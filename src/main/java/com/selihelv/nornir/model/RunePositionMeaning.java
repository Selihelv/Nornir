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
public class RunePositionMeaning {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "rune_id")
    private Rune rune;

    @Enumerated(EnumType.STRING)
    private PositionEnum position;

    @Column(length = 1000)
    private String upright;

    @Column(length = 1000)
    private String reversed;




}
