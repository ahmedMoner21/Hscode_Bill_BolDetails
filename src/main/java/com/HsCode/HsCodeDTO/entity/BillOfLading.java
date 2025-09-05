package com.HsCode.HsCodeDTO.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Data
@Table(name = "bill_of_lading")
public class BillOfLading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nbr")
    private String nbr;

    @Column(name = "agent_id")
    private int agent_id;

    @CreationTimestamp
    @Column(name = "time_stamp")
    private String time_stamp;

    @Column(name = "changer_id")
    private int changer_id;


    public BillOfLading() {
    }

    public BillOfLading(String nbr, int agent_id, int changer_id) {
        this.nbr = nbr;
        this.agent_id = agent_id;
        this.changer_id = changer_id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNbr() {
        return nbr;
    }

    public void setNbr(String nbr) {
        this.nbr = nbr;
    }

    public int getAgent_id() {
        return agent_id;
    }

    public void setAgent_id(int agent_id) {
        this.agent_id = agent_id;
    }

    public String getTimeStamp() {
        return time_stamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.time_stamp = timeStamp;
    }

    public int getChanger_id() {
        return changer_id;
    }

    public void setChanger_id(int changer_id) {
        this.changer_id = changer_id;
    }
}
