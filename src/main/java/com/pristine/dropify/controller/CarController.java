package com.pristine.dropify.controller;

import com.pristine.dropify.config.RabbitMQConfig;
import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.dto.request.CarRequest;
import com.pristine.dropify.entity.Car;
import com.pristine.dropify.service.CarService;
import com.pristine.dropify.service.impl.RabbitMQService;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.GetResponse;
import org.springframework.amqp.rabbit.connection.Connection;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Queue;

@RestController
@RequestMapping("/api/car")
public class CarController {

    @Autowired
    private CarService carService;

    @Autowired
    private ConnectionFactory connectionFactory;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private RabbitMQService rabbitMQService;

    @GetMapping("/list")
    public ResponseEntity<CommonResponse<List<Car>>> getCars(@RequestParam("userId") Long userId){
        CommonResponse<List<Car>> cars = carService.getCars(userId);
        return new ResponseEntity<>(cars, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<CommonResponse<Car>> addCar(@RequestBody CarRequest carRequest){
        CommonResponse<Car> addedCar = carService.addCar(carRequest);
        return new ResponseEntity<>(addedCar, HttpStatus.CREATED);
    }

    @PostMapping("/delete")
    public ResponseEntity<CommonResponse<Car>> deleteCar(@RequestParam("carId") long carId){
        CommonResponse<Car> addedCar = carService.deleteCar(carId);
        return new ResponseEntity<>(addedCar, HttpStatus.OK);
    }

    @PostMapping("/call")
    public ResponseEntity<CommonResponse<Car>> callCar(@RequestParam("carId") long carId){
        carService.callCar(carId);
        return new ResponseEntity<>(null, HttpStatus.CREATED);
    }

    @PostMapping("/consume-once")
    public ResponseEntity<CommonResponse<Car>> processCar() {
        CommonResponse<Car> carCommonResponse = carService.processCar();
        return new ResponseEntity<>(carCommonResponse, carCommonResponse.getHttpStatus());
    }

    @GetMapping("/viewList")
    public ResponseEntity<CommonResponse<Queue<Car>>> viewList() {
        CommonResponse<Queue<Car>> carCommonResponse = carService.viewList();
        return new ResponseEntity<>(carCommonResponse, carCommonResponse.getHttpStatus());
    }

    @GetMapping("/size")
    public int getQueueSize() {
        return carService.getQueueSize(RabbitMQConfig.CALL_QUEUE);
    }

//    @GetMapping("/all")
//    public List<Map<String, Object>> getAllMessages() {
//        return rabbitMQService.getMessagesFromQueue(RabbitMQConfig.CALL_QUEUE);
//    }
}
