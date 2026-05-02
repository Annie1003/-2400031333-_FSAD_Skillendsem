package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class Transport {
 @Id
 private int transportId;
 private String name;
 private Date date;
 private String status;

 public int getTransportId(){return transportId;}
 public void setTransportId(int id){this.transportId=id;}
 public String getName(){return name;}
 public void setName(String n){this.name=n;}
 public Date getDate(){return date;}
 public void setDate(Date d){this.date=d;}
 public String getStatus(){return status;}
 public void setStatus(String s){this.status=s;}
}