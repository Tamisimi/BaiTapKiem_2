package org.example.miniproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDate;

@Entity
@Getter
@Setter
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, max = 150, message = "Tên vật phẩm quá ngắn")
    private String itemName;

    @NotBlank(message = "Tên không được để trống")
    private String gameTitle;

    private Double marketPrice;

    @PastOrPresent(message = "Không được là ngày trong tương lai")
    private LocalDate dropRate;

    private String itemImage;
    private Boolean isTradeable = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;
}
