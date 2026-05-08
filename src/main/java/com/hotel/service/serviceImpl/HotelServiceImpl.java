package com.hotel.service.serviceImpl;

import com.hotel.exception.ResourceNotFoundException;
import com.hotel.service.entities.Hotel;
import com.hotel.service.repository.HotelRepository;
import com.hotel.service.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    HotelRepository repository;

    @Override
    public Hotel createHotel(Hotel hotel) {
        int number = new Random().nextInt(9000) + 1000;
        hotel.setHotelid(hotel.getName().split(" ")[0] + String.valueOf(number));
        Hotel hotel1 = repository.save(hotel);
        return hotel1;
    }

    @Override
    public List<Hotel> getAllHotels() {
        return repository.findAll();
    }

    @Override
    public Hotel getHotel(String id) {
        Optional<Hotel> op = repository.findById(id);
        return op.orElseThrow(()-> new ResourceNotFoundException("Hotel not found with this :"+id));
    }
}
