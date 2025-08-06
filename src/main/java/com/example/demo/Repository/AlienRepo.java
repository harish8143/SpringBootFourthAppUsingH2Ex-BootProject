package com.example.demo.Repository;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.Table.Alien;

public interface AlienRepo  extends CrudRepository<Alien, Integer>{

}
