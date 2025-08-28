package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.cache.wheathercache;
import com.example.demo.entity.wheather;
import com.example.demo.repo.wheatherrepo;

@Service

public class wheatherserviceImpl implements wheatherservice {

	@Autowired
	wheatherrepo repo;
	
	@Autowired

	wheathercache cache;

	@Override
	public void addwheatherdetails(wheather w) {
		repo.save(w);

	}

	@Override
	public wheather getwheather(int cityid) {

		if (cache.check(cityid)) {
			return cache.getdata(cityid);
		}

		  System.out.println("get data from DB");
		// TODO Auto-generated method stub
		wheather w = repo.findById(cityid).get();

		cache.store(w);
		return w;
	}

}














