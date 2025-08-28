package com.example.demo.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.entity.wheather;
import com.example.demo.repo.wheatherrepo;

import jakarta.annotation.PostConstruct;

@Component
public class wheathercache {
	
	@Autowired
	wheatherrepo repo;
 
	// List<wheather> l = new ArrayList<>();

	Map<Integer, wheather> m = new HashMap<>();

	public void store(wheather w) {
		
		System.out.println("Store Data in cache ");

		m.put(w.getCityId(), w);

	}
	
	@PostConstruct
	public void findalldatafromdb() {
	   List<wheather> list = repo.findAll();
	   
	   System.out.println("fatching all data from db");
	   
	   for(wheather w :list)
	   {
		   m.put(w.getCityId(), w);
	   }
	   
	   
	   
	}
	
	
	
	

	public wheather getdata(int cityid) {
		System.out.println("Get Data from cache ");

		return m.get(cityid);
	}

	public boolean check(int cityid) {
		
		System.out.println("check Data");

		return m.containsKey(cityid);
	}
	
	public void clearcache () {
		
		
		System.out.println("clear cache");
		m.clear();
	}

}
