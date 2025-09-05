package com.HsCode.HsCodeDTO.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Data
@Table(name = "companies")
public class Companies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tax_number", nullable = false, unique = true)
    private String tax_number;

    @Column(name = "comp_name")
    private String comp_name;

    @CreationTimestamp
    @Column(name = "time_stamp")
    private String time_stamp;

    @Column(name = "changer_id")
    private int changer_id;

    public Companies() {
    }

    public Companies(String tax_number, String comp_name, int changer_id) {
        this.tax_number = tax_number;
        this.comp_name = comp_name;
        this.changer_id = changer_id;
    }

    public String getTax_number() {
        return tax_number;
    }

    public void setTax_number(String tax_number) {
        this.tax_number = tax_number;
    }

    public String getComp_name() {
        return comp_name;
    }

    public void setComp_name(String comp_name) {
        this.comp_name = comp_name;
    }

    public int getChanger_id() {
        return changer_id;
    }

    public void setChanger_id(int changer_id) {
        this.changer_id = changer_id;
    }
}
