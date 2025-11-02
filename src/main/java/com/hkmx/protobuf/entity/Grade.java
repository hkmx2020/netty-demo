package com.hkmx.protobuf.entity;

import com.hkmx.protobuf.annotation.ProtoBuf;
import com.hkmx.protobuf.protoentity.GradeBuf;

import java.util.List;
import java.util.Map;

/**
 * @author maoxwa
 * @version 1.0
 * @date 2021/7/24 23:07
 */
@ProtoBuf(target = GradeBuf.Grade.class)
public class Grade {

    private String name;

    private Long score;

    private Boolean result;

    private Byte type;

    private Integer age;

    private List<Boolean> booarr;

    private Map<String, Integer> status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getScore() {
        return score;
    }

    public void setScore(Long score) {
        this.score = score;
    }

    public Boolean getResult() {
        return result;
    }

    public void setResult(Boolean result) {
        this.result = result;
    }

    public Byte getType() {
        return type;
    }

    public void setType(Byte type) {
        this.type = type;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public List<Boolean> getBooarr() {
        return booarr;
    }

    public void setBooarr(List<Boolean> booarr) {
        this.booarr = booarr;
    }

    public Map<String, Integer> getStatus() {
        return status;
    }

    public void setStatus(Map<String, Integer> status) {
        this.status = status;
    }
}
