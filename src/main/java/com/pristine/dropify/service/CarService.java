package com.pristine.dropify.service;

import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.dto.request.CarRequest;
import com.pristine.dropify.entity.Car;

import java.util.List;
import java.util.Queue;

public interface CarService {
    CommonResponse<List<Car>> getCars(Long userId);

    CommonResponse<Car> addCar(CarRequest carRequest);

    CommonResponse<Car> deleteCar(long carId);

    //    CommonResponse<Car> callCar(long carId);
    void callCar(long carId);

    CommonResponse<Car> processCar();
    CommonResponse<Queue<Car>> viewList();
    int getQueueSize(String queueName);
}
