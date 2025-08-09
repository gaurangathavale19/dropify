package com.pristine.dropify.service.impl;

import com.pristine.dropify.config.RabbitMQConfig;
import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.dto.request.CarRequest;
import com.pristine.dropify.entity.Car;
import com.pristine.dropify.exception.CommonException;
import com.pristine.dropify.repository.CarRepository;
import com.pristine.dropify.service.CarService;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CarServiceImpl implements CarService {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private RabbitMQService rabbitMQService;

    @Autowired
    private RabbitAdmin rabbitAdmin;

    private static Queue<Car> localQueue = new LinkedList<>();

    private static int counter = 1;

    @Override
    public CommonResponse<List<Car>> getCars(Long userId) {
        List<Car> cars = carRepository.findCarsByUserId(userId);

        return new CommonResponse<>(true, "Retrieved cars successfully", cars, HttpStatus.OK);
    }

    @Override
    public CommonResponse<Car> addCar(CarRequest carRequest) {
        Car car = new Car();
        car.setRecordVersion(1L);
        if(carRequest.getCarId() != null){
            car = carRepository.findById(carRequest.getCarId()).orElseThrow(() -> new CommonException("Car not found"));
            car.setRecordVersion(car.getRecordVersion() + 1);
        }
        car.setCarNumber(carRequest.getCarNumber());
        car.setModel(carRequest.getModel());

        // TODO:
        car.setUserId(1L);
        car = carRepository.save(car);
        return new CommonResponse<>(true, "Added car successfully", car, HttpStatus.CREATED);
    }

    @Override
    public CommonResponse<Car> deleteCar(long carId) {
        Car car = carRepository.findById(carId).orElseThrow(() -> {
            return new CommonException("Car not found");
        });

        car.setRecordVersion(-1L);
        car = carRepository.save(car);
        return new CommonResponse<>(true, "Deleted car successfully", car, HttpStatus.CREATED);
    }

    @Override
    public void callCar(long carId) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.CALL_EXCHANGE,
                RabbitMQConfig.CALL_ROUTING_KEY,
                new Object[]{carId, counter++}
        );
        System.out.println("📤 Sent call request for carId: " + carId);
    }

    @Override
    public CommonResponse<Car> processCar() {
        if(!localQueue.isEmpty()){
            Car car = localQueue.poll();
            return new CommonResponse<>(true, "Processed car: " + car.getCarNumber() + " successfully", car, HttpStatus.OK);
        }
        return new CommonResponse<>(false, "No cars to process", null, HttpStatus.BAD_REQUEST);


    }

    @Override
    public CommonResponse<Queue<Car>> viewList() {
        while(localQueue.size() < 5){
            Object objects = rabbitTemplate.receiveAndConvert(RabbitMQConfig.CALL_QUEUE);
            if (objects != null) {
                Object[] message = (Object[]) objects;
                System.err.println(message[0] + " " + message[1]);
                Car car = carRepository.findById(Long.valueOf(message[0].toString())).orElseThrow(() -> new CommonException("Car not found"));
                car.setCurrentRank(Long.valueOf(message[1].toString()));
                localQueue.add(car);
            }
            else{
                return new CommonResponse<>(true, "Retrieved cars successfully", localQueue, HttpStatus.OK);
            }
        }
        return new CommonResponse<>(true, "Retrieved cars successfully", localQueue, HttpStatus.OK);
    }

    @Override
    public int getQueueSize(String queueName) {
        int size = 0;
        Properties props = rabbitAdmin.getQueueProperties(queueName);
        if (props != null) {
            Object count = props.get(RabbitAdmin.QUEUE_MESSAGE_COUNT);
            size = count != null ? (Integer) count : 0;
        }
        return size + localQueue.size();
    }

//    @Override
//    public int getQueueSize(String queueName) {
//        Properties props = rabbitAdmin.getQueueProperties(queueName);
//        if (props != null) {
//            Object count = props.get(RabbitAdmin.QUEUE_MESSAGE_COUNT);
//            return count != null ? (Integer) count : 0;
//        }
//        return 0;
//    }



}
