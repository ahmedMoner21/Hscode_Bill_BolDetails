package com.HsCode.HsCodeDTO.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "bol_details")
public class BolDetails {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "serial_number")
    private String serial_number;

    @Column(name = "hscode_id")
    private Long hscode_id;

    @Column(name = "bill_id")
    private Long bill_id;

    @Column(name = "weight")
    private Float weight;

    @Column(name = "volume")
    private Float volume;

    @Column(name = "count")
    private Integer count;

    @CreationTimestamp
    @Column(name = "time_stamp")
    private LocalDate time_stamp;

    @Column(name = "changer_id")
    private int changer_id;

    public BolDetails() {
    }

    public BolDetails(String serial_number, Long hscode_id, Long bill_id, Float weight, Float volume, Integer count, int changer_id) {
        this.serial_number = serial_number;
        this.hscode_id = hscode_id;
        this.bill_id = bill_id;
        this.weight = weight;
        this.volume = volume;
        this.count = count;
        this.changer_id = changer_id;
    }

    public String getSerial_number() {
        return serial_number;
    }

    public void setSerial_number(String serial_number) {
        this.serial_number = serial_number;
    }

    public Long getHscode_id() {
        return hscode_id;
    }

    public void setHscode_id(Long hscode_id) {
        this.hscode_id = hscode_id;
    }

    public Long getBill_id() {
        return bill_id;
    }

    public void setBill_id(Long bill_id) {
        this.bill_id = bill_id;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getVolume() {
        return volume;
    }

    public void setVolume(Float volume) {
        this.volume = volume;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public int getChanger_id() {
        return changer_id;
    }

    public void setChanger_id(int changer_id) {
        this.changer_id = changer_id;
    }

    public LocalDate getTime_stamp() {
        return time_stamp;
    }

    public void setTime_stamp(LocalDate time_stamp) {
        this.time_stamp = time_stamp;
    }
}
