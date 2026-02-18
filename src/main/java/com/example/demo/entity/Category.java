package com.example.demo.entity;

import com.example.demo.entity.enums.CategoryType;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private CategoryType name;

    private int maxCapacity;

    private BigDecimal basePrice;

    @OneToMany(mappedBy = "category")
    private List<Room> rooms;
}