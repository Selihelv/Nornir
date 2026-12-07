package com.selihelv.nornir.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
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
