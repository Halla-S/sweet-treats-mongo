package com.example.sweet.repository;

import com.example.sweet.entity.OrderDelivery;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderDeliveryRepository extends MongoRepository<OrderDelivery, String> {
}
