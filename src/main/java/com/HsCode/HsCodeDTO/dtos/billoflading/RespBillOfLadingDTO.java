package com.HsCode.HsCodeDTO.dtos.billoflading;

public class RespBillOfLadingDTO {
    private String nbr;
    private int agent_id;

    public int getAgent_id() {
        return agent_id;
    }

    public void setAgent_id(int agent_id) {
        this.agent_id = agent_id;
    }

    public String getNbr() {
        return nbr;
    }

    public void setNbr(String nbr) {
        this.nbr = nbr;
    }
}
