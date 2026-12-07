package com.selihelv.nornir.model;

import com.selihelv.nornir.enums.AettEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rune {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @Column(unique = true)
    private String symbol;

    @Enumerated(EnumType.STRING)
    private AettEnum aett;


    private String translation;


    @Column(length = 1000)
    private String uprightMeaning;


    @Column(length = 1000)
    private String reversedMeaning;


    private Boolean reversible;


    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> keywords;

}
