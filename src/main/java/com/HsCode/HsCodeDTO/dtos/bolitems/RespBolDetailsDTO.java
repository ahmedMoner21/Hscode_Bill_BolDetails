package com.HsCode.HsCodeDTO.dtos.bolitems;



public class RespBolDetailsDTO {

    private String serial_number;
    private Long hscode_id;
    private Long bill_id;
    private Float weight;
    private Float volume;
    private Integer count;
    private int changer_id;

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

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Float getVolume() {
        return volume;
    }

    public void setVolume(Float volume) {
        this.volume = volume;
    }

    public int getChanger_id() {
        return changer_id;
    }

    public void setChanger_id(int changer_id) {
        this.changer_id = changer_id;
    }
}
