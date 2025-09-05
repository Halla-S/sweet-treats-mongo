package com.example.sweet.service;

import com.example.sweet.entity.Courier;

import java.util.List;

public interface CourierService {

    List<Courier> couriers() throws Exception;



    List<Courier> eligible(String id) throws Exception;

//    Courier preferredCourier(String orderTime, double distance, boolean fridge) throws Exception;

//    Courier cheapestCourier(String orderTime, double distance, boolean fridge) throws Exception;

    Courier oneCourier(String id);

    Courier addCourier(Courier courier);



    String deleteCourier(String id);
}
