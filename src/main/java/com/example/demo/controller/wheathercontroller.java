package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.wheather;
import com.example.demo.service.wheatherservice;

@RestController

public class wheathercontroller {

	@Autowired

	 wheatherservice service;

	@PostMapping("wheather")

	String addwheather(@RequestBody wheather w)

	{
		service.addwheatherdetails(w);

		return " WheatherAdd";
	}
	
	
	
	@GetMapping("wheather/{id}")
	
	wheather getwheather (@PathVariable int id)
	{
		return service.getwheather(id);
	}
	
	

}


















