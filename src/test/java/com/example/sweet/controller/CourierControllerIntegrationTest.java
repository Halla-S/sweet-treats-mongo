package com.example.sweet.controller;

import com.example.sweet.entity.Courier;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc

public class CourierControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;




    @Test
    public void getCouriers() throws Exception {
        ResponseEntity<List> response =
                this.restTemplate.getForEntity("http://localhost:" + port + "/sweetTreats/couriers/", List.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));
    }


    @Test
    public void getEligibleCouriers() throws Exception {
        ResponseEntity<List> response =
                this.restTemplate.getForEntity("http://localhost:" + port + "/sweetTreats/eligibleCouriers/2", List.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));
    }

    @Test
    public void getCheapestCourier() throws Exception {
        ResponseEntity<Courier> response =
                this.restTemplate.getForEntity("http://localhost:" + port + "/sweetTreats/cheapestCourier/2", Courier.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));
    }


    @Test
    public void getPreferredCourier() throws Exception {
        ResponseEntity<Courier> response =
                this.restTemplate.getForEntity("http://localhost:" + port + "/sweetTreats/preferredCourier/2", Courier.class);

        assertThat(response.getStatusCode(), equalTo(HttpStatus.OK));
    }


}


