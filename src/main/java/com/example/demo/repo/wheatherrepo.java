package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.wheather;

public interface wheatherrepo extends JpaRepository<wheather, Integer>{

}
