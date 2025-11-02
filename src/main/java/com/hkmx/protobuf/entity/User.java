package com.hkmx.protobuf.entity;

import com.hkmx.protobuf.annotation.ProtoBuf;
import com.hkmx.protobuf.protoentity.UserBuf;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

@ProtoBuf(target = UserBuf.User.class)
public class User implements Serializable {

    private byte byte1;
    private byte[] byte2;
    private Byte byte3;
    private String name;
    private boolean bool1;
    private Boolean bool2;
    private int int1;
    private Integer int2;
    private long long1;
    private Long long2;
    private float float1;
    private Float float2;
    private double double1;
    private Double double2;
    private Grade grade;
    private List<Long> longarr;
    private List<Boolean> booarr;
    private List<Grade> gradearr;
    private Map<String, Integer> status;
    private Set<Grade> gradeSet;

    public Set<Grade> getGradeSet() {
        return gradeSet;
    }

    public void setGradeSet(Set<Grade> gradeSet) {
        this.gradeSet = gradeSet;
    }

    public byte getByte1() {
        return byte1;
    }

    public void setByte1(byte byte1) {
        this.byte1 = byte1;
    }

    public byte[] getByte2() {
        return byte2;
    }

    public void setByte2(byte[] byte2) {
        this.byte2 = byte2;
    }

    public Byte getByte3() {
        return byte3;
    }

    public void setByte3(Byte byte3) {
        this.byte3 = byte3;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean getBool1() {
        return bool1;
    }

    public void setBool1(boolean bool1) {
        this.bool1 = bool1;
    }

    public Boolean getBool2() {
        return bool2;
    }

    public void setBool2(Boolean bool2) {
        this.bool2 = bool2;
    }

    public int getInt1() {
        return int1;
    }

    public void setInt1(int int1) {
        this.int1 = int1;
    }

    public Integer getInt2() {
        return int2;
    }

    public void setInt2(Integer int2) {
        this.int2 = int2;
    }

    public long getLong1() {
        return long1;
    }

    public void setLong1(long long1) {
        this.long1 = long1;
    }

    public Long getLong2() {
        return long2;
    }

    public void setLong2(Long long2) {
        this.long2 = long2;
    }

    public float getFloat1() {
        return float1;
    }

    public void setFloat1(float float1) {
        this.float1 = float1;
    }

    public Float getFloat2() {
        return float2;
    }

    public void setFloat2(Float float2) {
        this.float2 = float2;
    }

    public double getDouble1() {
        return double1;
    }

    public void setDouble1(double double1) {
        this.double1 = double1;
    }

    public Double getDouble2() {
        return double2;
    }

    public void setDouble2(Double double2) {
        this.double2 = double2;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public List<Long> getLongarr() {
        return longarr;
    }

    public void setLongarr(List<Long> longarr) {
        this.longarr = longarr;
    }

    public List<Boolean> getBooarr() {
        return booarr;
    }

    public void setBooarr(List<Boolean> booarr) {
        this.booarr = booarr;
    }

    public List<Grade> getGradearr() {
        return gradearr;
    }

    public void setGradearr(List<Grade> gradearr) {
        this.gradearr = gradearr;
    }

    public Map<String, Integer> getStatus() {
        return status;
    }

    public void setStatus(Map<String, Integer> status) {
        this.status = status;
    }
}
