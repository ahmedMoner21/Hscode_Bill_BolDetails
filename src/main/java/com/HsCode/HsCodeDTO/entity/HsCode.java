package com.HsCode.HsCodeDTO.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "hscode")
public class HsCode {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "hscode_number", nullable = false, unique = true)
    private Double hscodeNumber;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @CreationTimestamp
    @Column(name ="time_stamp")
    private LocalDateTime time_stamp;
    @Column(name = "changer_id")
    private Long changer_id;



    public HsCode() {
    }

    public HsCode(Double hscode_number, String name, String description, Long changer_id) {
        this.hscodeNumber = hscode_number;
        this.name = name;
        this.description = description;
        this.changer_id = changer_id;
    }

    public Double getHscode_number() {
        return hscodeNumber;
    }

    public void setHscode_number(Double hscode_number) {
        this.hscodeNumber = hscode_number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }

    public LocalDateTime getTime_stamp() {
        return time_stamp;
    }

    public void setTime_stamp(LocalDateTime time_stamp) {
        this.time_stamp = time_stamp;
    }

    public Long getChanger_id() {
        return changer_id;
    }

    public void setChanger_id(Long changer_id) {
        this.changer_id = changer_id;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
