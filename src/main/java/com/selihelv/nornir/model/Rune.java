package com.selihelv.nornir.model;

import com.selihelv.nornir.enums.AettEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.UniqueElements;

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


    private String uprightMeaning;


    private String reversedMeaning;


    private Boolean reversible;


    private List<String> keywords;

}
