package com.example.sweet.controller;

import com.example.sweet.entity.Courier;
import com.example.sweet.service.CourierService;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.internal.bytebuddy.matcher.ElementMatchers.is;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.mockito.Mockito.verify;
import static org.mockito.internal.verification.VerificationModeFactory.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;




@RunWith(SpringRunner.class)
@WebMvcTest(CourierController.class)
class CourierControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockBean
    CourierService courierService;
    Courier courier1 = new Courier("Bobby",1.75,true, LocalTime.parse("10:00"),LocalTime.parse("10:00"),4.5,0,0);
    Courier courier2 = new Courier("Martin",1.5,true,LocalTime.parse("10:00"),LocalTime.parse("10:00"),4.5,0,0);
    Courier courier3 = new Courier("Geoff",2,true,LocalTime.parse("10:00"),LocalTime.parse("10:00"),4.5,0,0);



    @Test
    void getAllCouriers1() throws Exception {

        mockMvc.perform(get("/sweet/couriers"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().json("[]"));

        verify(courierService, times(1)).couriers();



    }

    @Test
    public void getAllCouriers() throws Exception {
        List<Courier> couriers = new ArrayList<>(Arrays.asList(courier1,courier2,courier3));

        Mockito.when(courierService.couriers()).thenReturn(couriers);

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/sweet/couriers")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].name").value("Bobby"))
        .andExpect(jsonPath("$[1].name").value("Martin"))
         .andExpect(jsonPath("$[2].name").value("Geoff"));
    }






//    @Test
//    public void getAllEligible() throws Exception {
//List<Courier> eCouriers = new ArrayList<>(Arrays.asList(courier1,courier3));
//        Mockito.when(courierService.eligible("10:00", 3, false)).thenReturn(eCouriers);
//
//        mockMvc.perform(MockMvcRequestBuilders
//                        .get("/sweet/eligible?ordertime=10:00&distance=3&fridge=false")
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$", hasSize(2)))
//                .andExpect(jsonPath("$[0].name").value("Bobby"))
//        .andExpect(jsonPath("$[1].name").value("Geoff"));
//    }





//    @Test
//    void preferredCourier() throws Exception {
//        Courier preferredCourier = courier3;
//        Mockito.when(courierService.preferredCourier(LocalTime.parse("10:00"), 3.5, false)).thenReturn(preferredCourier);
//
//        mockMvc.perform(MockMvcRequestBuilders
//                        .get("/sweet/preferred?ordertime=10:00&distance=3.5&fridge=false")
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.*", hasSize(8)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("Geoff"));
//    }
//

//    @Test
//    void cheapestCourier() throws Exception {
//        Mockito.when(courierService.cheapestCourier(1)).thenReturn(courier1);
//
//        mockMvc.perform(MockMvcRequestBuilders
//                        .get("/sweet/cheapestCourier/1")
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.*", hasSize(9)))
//                .andExpect(jsonPath("$.name").value("Bobby"));
//    }
//    void cheapestCourier() throws Exception {
//
//        Mockito.when(courierService.cheapestCourier("10:00", 3.5, false)).thenReturn(courier1);
//        mockMvc.perform(MockMvcRequestBuilders
//                        .get("/sweet/cheapest?ordertime=10:00&distance=3.5&fridge=false")
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.*", hasSize(8)))
//                .andExpect(jsonPath("$.name").value("Bobby"));
//    }



}