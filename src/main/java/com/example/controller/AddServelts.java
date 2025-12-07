package com.example.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.*;
import com.example.service.*;

@Controller
public class AddServelts {
	
	

	
	
	@RequestMapping("/add")
	public ModelAndView add(@RequestParam("input1") int i, @RequestParam("input2") int j)
	{
		
		
		AddService as = new AddService();
		int k=as.adding(i, j);
		
	
		ModelAndView mv = new ModelAndView();
		mv.setViewName("addForm");
		mv.addObject("result", k);
		return mv;
	}

}
