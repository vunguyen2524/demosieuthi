package com.example.demosieuthi.entity;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name="chitietmathang")
@Getter
@Setter

public class Chitietmathang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Positive
    @Column(name = "gia")
    private BigDecimal gia;


    @ManyToOne
    @JoinColumn(name = "masmh")
    private Mathang mathang;

    @ManyToOne
    @JoinColumn(name = "mancc")
    private Nguoicungcap nguoicungcap;



}
