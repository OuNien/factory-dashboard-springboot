package com.factory.dashboard.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "defects")
public class DefectRecord {

    @Id
    private String id;

    private String lotId;
    private String defectType;
    private String location;
    private Double x;
    private Double y;

    public DefectRecord() {}

    public DefectRecord(String lotId, String defectType, String location, Double x, Double y) {
        this.lotId = lotId;
        this.defectType = defectType;
        this.location = location;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public String getLotId() { return lotId; }
    public void setLotId(String lotId) { this.lotId = lotId; }
    public String getDefectType() { return defectType; }
    public void setDefectType(String defectType) { this.defectType = defectType; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Double getX() { return x; }
    public void setX(Double x) { this.x = x; }
    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }
}
