package com.HsCode.HsCodeDTO.dtos.billoflading;

public class ReqBillOfLadingDTO {

    private String nbr;
    private int agent_id;
    private int changer_id;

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

    public int getChanger_id() {
        return changer_id;
    }

    public void setChanger_id(int changer_id) {
        this.changer_id = changer_id;
    }
}
