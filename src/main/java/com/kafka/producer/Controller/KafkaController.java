package com.kafka.producer.Controller;


import com.kafka.producer.service.Producer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/kafkaapp")
public class KafkaController {

    @Autowired
    Producer producer;
    @PostMapping(value = "/post")
    public void senMessages(@RequestParam("msg") String message){
        producer.publishToTopic(message);
    }


}
