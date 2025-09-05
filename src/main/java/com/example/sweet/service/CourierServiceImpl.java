package com.example.sweet.service;
import com.example.sweet.entity.Courier;
import com.example.sweet.exception.CourierNotFoundException;
import com.example.sweet.repository.CourierRepository;
import com.example.sweet.entity.OrderDelivery;
import com.example.sweet.repository.OrderDeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

// important to add the bean below, or the app will stop(I added only the name of the package where)
// my repository is.
//@EnableJpaRepositories("com/example/sweet/repository")
@ComponentScan
// the above annotation is to scan all components that has the @component annotation
@Service
public class CourierServiceImpl implements CourierService {
    public static final Logger LOGGER = Logger.getLogger(CourierServiceImpl.class.getName());


    @Autowired

    Courier courier;


    @Autowired
    private CourierRepository repository;
    @Autowired
    private OrderDeliveryRepository orderDeliveryRepository;
    private MongoTemplate mongoTemplate;

    public CourierServiceImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }





    public List<Courier> couriers() {
        LOGGER.log(Level.INFO, "GET request to /couriers to get all couriers!");
        return repository.findAll();

    }

    @Override
    public List<Courier> eligible(String id) throws Exception {

        Optional<OrderDelivery> orderDelivery = orderDeliveryRepository.findById(id);
        if (orderDelivery.isPresent()) {
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS ZZZ");

            Query result;
            OrderDelivery orderDelivery1 = orderDelivery.get();
            if (!orderDelivery1.isFridgeRequired()) {

                String formattedTime = orderDelivery1.getOrderTime().toString();


                result = Query.query(new Criteria()
                        .andOperator(Criteria.where("start_time").lte(df.parse("2022-10-14 "+formattedTime+".000 UTC"))
                                , Criteria.where("end_time").gte(df.parse("2022-10-14 "+formattedTime+".000 UTC"))
                                , Criteria.where("maxDistance").gte(orderDelivery1.getDistance()))


                ).with(Sort.by(Sort.Direction.ASC, "charge"));
                List<Courier> eOnes = mongoTemplate.find(result, Courier.class);
                    LOGGER.log(Level.INFO, "GET request to /eligibleCouriers is successful!");
                    return eOnes;

            } else {
                String formattedTime = orderDelivery1.getOrderTime().toString();
//                2022-10-14 09:52.000 UTC
//                2022-10-12 08:28:00.000 UTC
                result = Query.query(new Criteria()
                        .andOperator(Criteria.where("start_time").lte(df.parse("2022-10-14 "+formattedTime+".000 UTC"))
                                , Criteria.where("end_time").gte(df.parse("2022-10-14 "+formattedTime+".000 UTC"))
                                , Criteria.where("maxDistance").gte(orderDelivery1.getDistance())
                                , Criteria.where("fridge").is(true))

                ).with(Sort.by(Sort.Direction.ASC, "charge"));
                List<Courier> eOnes = mongoTemplate.find(result, Courier.class);

                    eOnes.stream().map(p -> p.setOrderCost(orderDelivery1)).collect(Collectors.toList());
                    eOnes.stream().map(p -> p.setTipping(orderDelivery1)).collect(Collectors.toList());

                    LOGGER.log(Level.INFO, "GET request to /eligibleCouriers is successful!");
                    return eOnes;



            }


        }
        LOGGER.log(Level.WARNING, "GET request to /eligible, no customer with this id!");

        throw new CourierNotFoundException("no customer with this id!");
    }




//    @Override
//    public Courier preferredCourier(String orderTime, double distance, boolean fridge) throws Exception {
//
//        OrderDelivery customer = new OrderDelivery(orderTime,distance,fridge);
//
//            if (eligible(orderTime, distance,fridge).size() == 0) {
//                LOGGER.log(Level.WARNING, "GET request to /preferredCourier, no courier is eligible for this order!");
//
//                throw new CourierNotFoundException("No courier found for this order!");
//
//            }
//
//            courier.preferredCourier(customer, repository.findAll()).setOrderCost(customer);
//            courier.preferredCourier(customer, repository.findAll()).setTipping(customer);
//            LOGGER.log(Level.INFO, "GET request to /preferredCourier is successful!");
//            return courier.preferredCourier(customer, repository.findAll());
//
//    }
//
//
//    @Override
//    public Courier cheapestCourier(String orderTime, double distance, boolean fridge) throws Exception {
//        OrderDelivery customer = new OrderDelivery(orderTime,distance,fridge);
//            if (eligible(orderTime, distance,fridge).size() == 0) {
//                LOGGER.log(Level.WARNING, "GET request to /cheapestCouriers, no courier is eligible for this order!");
//
//                throw new CourierNotFoundException("No courier found for this order!");
//            }
//            LOGGER.log(Level.INFO, "GET request to /cheapestCouriers is successful!");
//
//            return eligible(orderTime, distance,fridge).get(0);
//
//    }
//
    @Override
    public Courier oneCourier(String id) {

        Optional<Courier> courier = repository.findById(id);
        if (courier.isPresent()) {
            LOGGER.log(Level.INFO, "GET request to /Couriers/" + id + " is successful!");

            return courier.get();

        }
        LOGGER.log(Level.WARNING, "GET request to /Couriers/" + id + " , no courier with this id!");
        throw new CourierNotFoundException(" No courier with this id!");
    }
//
//
    @Override
    public Courier addCourier(Courier courier) {

        LOGGER.log(Level.INFO, "POST request to /Couriers, a new courier is added!");
        return repository.save(courier);
    }

    @Override
    public String deleteCourier(String id) {


        Optional<Courier> courier = repository.findById(id);
        if (courier.isPresent()) {
            repository.deleteById(id);

            LOGGER.log(Level.INFO, "Delete request to /Couriers, courier with id =" + id + "is deleted!");
            return ("Courier with id =" + id + "is deleted!");


        }

        LOGGER.log(Level.WARNING, "Delete request to /couriers, no courier with id =" + id + " available!");
        throw new CourierNotFoundException(" No courier with this id!");

    }
//
//


}
