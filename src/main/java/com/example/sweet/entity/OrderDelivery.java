package com.example.sweet.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalTime;

@Document
public class OrderDelivery {
    @Id
    private String id;

    @Field("order-Time")
    LocalTime orderTime;

    @Field("distance")

    private double distance;

    @Field("fridgeRequired")

    private boolean fridgeRequired;


    public void setOrderTime(LocalTime orderTime) {
        this.orderTime = orderTime;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setFridgeRequired(boolean fridgeRequired) {
        this.fridgeRequired = fridgeRequired;
    }

    public OrderDelivery() {
    }

    public OrderDelivery(LocalTime orderTime, double distance, boolean fridgeRequired) {
        this.orderTime = orderTime;
        this.distance = distance;
        this.fridgeRequired = fridgeRequired;
    }

    public LocalTime getOrderTime() {
        return orderTime;
    }

    public double getDistance() {
        return distance;
    }

    public boolean isFridgeRequired() {
        return fridgeRequired;
    }



}
