package org.example.miniproject.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double dropRate;

    @OneToMany(mappedBy = "rarity", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<GameItem> gameItems = new ArrayList<>();

    public Rarity(){
    }

    public Rarity(String name, Double dropRate) {
        this.name = name;
        this.dropRate = dropRate;
    }
}
