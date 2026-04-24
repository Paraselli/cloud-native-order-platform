
package com.notify;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

 @KafkaListener(topics="orders")
 public void consume(String msg){
  System.out.println("Received: "+msg);
 }
}
