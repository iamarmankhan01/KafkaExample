package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import com.app.constants.AppConstants;

@SpringBootApplication
public class HotelappApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelappApplication.class, args);
	}

	@KafkaListener(topics = AppConstants.TOPIC, groupId = "group_customer_order")
	public void consumeMessage(String order) {
		System.out.println("_____________ Msg fetched from Kafka _________________");
		System.out.println(order);

	}

}
