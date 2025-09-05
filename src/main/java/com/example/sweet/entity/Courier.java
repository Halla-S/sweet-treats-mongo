package com.example.sweet.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


@Component
@Document
public class Courier {


    @Id
    private String _id;
    private String name;
    private double charge;

    private boolean fridge;

    @Field("start_time")
    private LocalTime startTime;

    @Field("end_time")
    private LocalTime endTime;



    private double maxDistance;
    @Field("cost")
    private double OrderCost;
    @Field("tipping")
    private double tipping;

    public double getTipping() {
        return tipping;
    }

    public double setTipping(OrderDelivery orderDelivery) {
        return this.tipping = tipping(orderDelivery);
    }

    public double getOrderCost() {
        return OrderCost;
    }

    public double setOrderCost(OrderDelivery orderDelivery) {

        return OrderCost = cost(orderDelivery);
    }




    public Courier() {
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public double getMaxDistance() {
        return maxDistance;
    }

    public Courier(String name, double charge, boolean fridge, LocalTime startTime, LocalTime endTime, double maxDistance, double tipping, double orderCost) {

        this.name = name;
        this.charge = charge;
        this.fridge = fridge;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxDistance = maxDistance;

    }

    public void setName(String name) {
        this.name = name;
    }


    public void setCharge(double charge) {
        this.charge = charge;
    }

    public void setFridge(boolean fridge) {
        this.fridge = fridge;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public void setMaxDistance(double maxDistance) {
        this.maxDistance = maxDistance;
    }

    public void setOrderCost(double orderCost) {
        OrderCost = orderCost;
    }

    public void setTipping(double tipping) {
        this.tipping = tipping;
    }

    public String getName() {
        return name;
    }

    public double getCharge() {
        return charge;
    }

    public boolean isFridge() {
        return fridge;
    }


    public double cost(OrderDelivery orderDelivery) {
        return this.getCharge() * orderDelivery.getDistance();
    }

    public double distanceDifference(OrderDelivery orderDelivery) {
        return this.maxDistance - orderDelivery.getDistance();
    }

    public boolean timing(OrderDelivery orderDelivery) {

        return (orderDelivery.getOrderTime().isBefore(this.endTime) || orderDelivery.getOrderTime().equals(this.endTime)) && (
                orderDelivery.getOrderTime().isAfter(this.startTime) || orderDelivery.getOrderTime().equals(this.startTime));
    }

    public static double tipping(OrderDelivery orderDelivery) {

        return orderDelivery.getDistance() * 0.75 < 1 ? 1 : orderDelivery.getDistance() * 0.75 > 3 ? 3 : orderDelivery.getDistance() * 0.75;
    }
    public List<Courier> eligibleCouriers(OrderDelivery orderDelivery, List<Courier> couriers) throws Exception {
        if (orderDelivery.isFridgeRequired()) {
            couriers = couriers.stream()
                    .filter(p -> p.timing(orderDelivery) && p.distanceDifference(orderDelivery) >= 0 && p.isFridge()).
                    sorted(Comparator.comparing((p -> p.cost(orderDelivery)))).collect(Collectors.toList());


            return couriers;

        } else {
            couriers = couriers.stream()
                    .filter(p -> p.timing(orderDelivery) && p.distanceDifference(orderDelivery) >= 0).
                    sorted(Comparator.comparing((p -> p.cost(orderDelivery)))).collect(Collectors.toList());
            return couriers;

        }

    }


    public Courier preferredCourier(OrderDelivery orderDelivery, List<Courier> couriers) throws Exception {
        List<Courier> listOfEligibleCouriers = eligibleCouriers(orderDelivery, couriers);
        Courier cheapestCourier;
        if (listOfEligibleCouriers.size() > 0) {

            boolean listOfCouriersWithGeoff = listOfEligibleCouriers.stream().map(Courier::getName).
                    collect(Collectors.toList()).contains("Geoff");
            cheapestCourier = (2 * orderDelivery.getDistance() - listOfEligibleCouriers.get(0).cost(orderDelivery) < 1) &&
                    listOfCouriersWithGeoff ? listOfEligibleCouriers.stream().filter(p -> p.getName().equals("Geoff")).collect(Collectors.toList()).get(0)
                    : listOfEligibleCouriers.get(0);

            return cheapestCourier;
        }
        throw new RuntimeException("No courier available for this order!");


    }


    public Courier cheapestCourier(OrderDelivery orderDelivery, List<Courier> couriers) throws Exception {
        List<Courier> listOfEligibleCouriers = eligibleCouriers(orderDelivery, couriers);
        if (listOfEligibleCouriers.size() > 0) {
            Courier cheapestCourier = listOfEligibleCouriers.get(0);
            return cheapestCourier;
        }

        throw new RuntimeException("No courier available for thiS order!");
    }



}
