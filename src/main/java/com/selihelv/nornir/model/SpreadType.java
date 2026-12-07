package com.selihelv.nornir.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpreadType {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String code;
    private String name;
    private Integer runeCount;

    @OneToMany(mappedBy = "spreadType", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<SpreadPosition> spreadPositions;
}
