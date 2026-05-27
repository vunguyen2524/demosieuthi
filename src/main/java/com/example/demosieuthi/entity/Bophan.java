package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "bophan")
public class                                                                                                     Bophan {

    @Id
    @Column(name = "mabp")
    @NotBlank(message = "Mã bộ phận không được để trống")
    private String mabp;

    @Column(name = "tenbp")
    @NotBlank(message = "Tên bộ phận không được để trống")
    private String tenbp;

    public Bophan() {
    }

    public String getMabp() {
        return mabp;
    }

    public void setMabp(String mabp) {
        this.mabp = mabp;
    }

    public String getTenbp() {
        return tenbp;
    }

    public void setTenbp(String tenbp) {
        this.tenbp = tenbp;
    }

}