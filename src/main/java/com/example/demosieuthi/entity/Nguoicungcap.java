package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "nguoicungcap")
public class Nguoicungcap {


    @Id
    @Column(name = "mancc")
    @NotBlank
    private String mancc;

    @NotBlank
    @Column(name = "tenncc")
    @Pattern(
            regexp = "^[A-Za-zÀ-ỹ\\s]+$"
    )
    private String tenncc;

    @NotBlank
    @Column(name = "diachi")
    private String diachi;



    public Nguoicungcap() {
    }

    public String getMancc() {
        return mancc;
    }

    public void setMancc(String mancc) {
        this.mancc = mancc;
    }

    public String getTenncc() {
        return tenncc;
    }

    public void setTenncc(String tenncc) {
        this.tenncc = tenncc;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }


}