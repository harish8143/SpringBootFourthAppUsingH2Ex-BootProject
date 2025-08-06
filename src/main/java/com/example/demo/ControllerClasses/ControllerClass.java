package com.example.demo.ControllerClasses;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Repository.AlienRepo;
import com.example.demo.Table.Alien;

@Controller
public class ControllerClass {
	
	@Autowired
	AlienRepo repo;
	
	@RequestMapping("/")
	public String home() {
		return "home.jsp";
	}
	
	@RequestMapping("/addAlien")
    public String addAlien(Alien alien) 
	{
     repo.save(alien);
    	return "home.jsp";
    }

}
