package com.example.userservice.consumer;

import com.example.userservice.repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

public class AuthServiceConsumer {

    private UserRepository userRepository;

    @Autowired
    AuthServiceConsumer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @KafkaListener(topics = "${spring.kafka.topic-json.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(Object eventData) {
        try{
            //userRepository.save(eventData);
            System.out.println("Hello");
        }
        catch (Exception ex){
            System.out.println("AuthServiceConsumer : Exception is thrown while consuming kafka event");
        }
    }

}
