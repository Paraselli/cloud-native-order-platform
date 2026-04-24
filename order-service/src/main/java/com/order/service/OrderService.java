
package com.order.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

 private final KafkaTemplate<String,String> kafka;

 public OrderService(KafkaTemplate<String,String> kafka){
  this.kafka=kafka;
 }

 public void publishOrder(String order){
  kafka.send("orders",order);
 }
}
