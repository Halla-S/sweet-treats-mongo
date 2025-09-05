package com.example.sweet.controller;


import com.example.sweet.entity.Courier;
import com.example.sweet.exception.CourierNotFoundException;
import com.example.sweet.service.CourierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// the annotation below works as combining @controller and @ResponseBody together
@RestController
@RequestMapping("sweet")
public class CourierController {

    @Autowired
    private CourierService courierService;

//Get all couriers
    @GetMapping("/couriers")
    public ResponseEntity<List<Courier>> getAllCouriers() throws Exception {
        List<Courier> list =courierService.couriers();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

// Get one courier by its id
    @GetMapping("/couriers/{id}")
    public ResponseEntity<Courier> oneCourier(@PathVariable("id") String id) throws Exception {
        try {
            return new ResponseEntity<Courier>(courierService.oneCourier(id), HttpStatus.OK);

        } catch (CourierNotFoundException courierNotFoundException) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Courier with this id is Not Found");
        }
    }



//Get all eligible couriers order an order with the id
@GetMapping("/eligible/{id}")
public ResponseEntity<List<Courier>> getEligible(@PathVariable("id") String id)
        throws Exception {
    try {
    List<Courier> list = courierService.eligible(id);


        return new ResponseEntity<>(list, HttpStatus.OK);

    }        catch(CourierNotFoundException e){
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,"A courier not found");
    }

}


    // Get the cheapest courier
//    @GetMapping("/cheapest")
//    public ResponseEntity<Courier> cheapestCourier() throws Exception {
//        try {
//            return new ResponseEntity<>(courierService.cheapestCourier(id), HttpStatus.OK);
//
//        } catch (CourierNotFoundException exception) {
//
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No customer with this id!");
//
//        }
//    }
//    @GetMapping("/cheapest")
//    public ResponseEntity<Courier> cheapestCourier(@RequestParam(value="ordertime") String orderTime,
//    @RequestParam(value = "distance") double distance,@RequestParam(value ="fridge" ) Boolean fridge) throws Exception {
//        try {
//            return new ResponseEntity<>(courierService.cheapestCourier(orderTime, distance, fridge), HttpStatus.OK);
//
//        }catch(CourierNotFoundException e){
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"A courier not found");
//        }
//    }




//Get the preferred courier

//    @GetMapping("/preferred")
//    public ResponseEntity<Courier> preferredCourier(@RequestParam(value="ordertime") String orderTime,
//                                                    @RequestParam(value = "distance") double distance,@RequestParam(value ="fridge" ) Boolean fridge) throws Exception {
//            return new ResponseEntity<>(courierService.preferredCourier(orderTime,distance,fridge), HttpStatus.OK);
//
//    }
//


    //Add a courier
    @PostMapping("/couriers")
    public ResponseEntity<Courier> getAddedCourier(@RequestBody Courier courier) {
        return new ResponseEntity<Courier>(courierService.addCourier(courier), HttpStatus.OK);

    }


//Delete a courier by id
    @DeleteMapping("/couriers/{id}")
    public ResponseEntity<String> deleteCouriers(@PathVariable String id) {

        try{
            courierService.deleteCourier(id);
            return new ResponseEntity<>("A courier of id "+id+" is deleted",HttpStatus.OK);

        }catch(CourierNotFoundException e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"A courier of id "+id+" is not found");
        }
    }






}



