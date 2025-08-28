package com.example.demo.scheduler;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.cache.wheathercache;

@Component
@EnableScheduling
public class cachescheduler {
	
	
	@Autowired
	
	wheathercache wheathercache;
	
	@Scheduled(fixedDelay = 5 , timeUnit = TimeUnit.SECONDS)
	public void m2() {
		 wheathercache.clearcache();
		 wheathercache.findalldatafromdb();
		 
	}

}
