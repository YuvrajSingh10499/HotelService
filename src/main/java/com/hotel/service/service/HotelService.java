package com.hotel.service.service;

import com.hotel.service.entities.Hotel;

import java.util.List;

public interface HotelService {

    // create Hotel
    public Hotel createHotel(Hotel hotel);

    // get All Hotels
    public List<Hotel> getAllHotels();

    // get single hotel
    public Hotel getHotel(String id);

}

