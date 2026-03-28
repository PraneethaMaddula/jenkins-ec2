package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;



@Controller

public class cseController {
	@Autowired
	cserepo repo;
	@RequestMapping("/form")
	public String cseform(Model model) {
		cseEntity info = new cseEntity();
		model.addAttribute("cseform",info);
		return "form";
	}
	@RequestMapping(path="/register", method=RequestMethod.POST)
	public String savedata(@ModelAttribute("cseform") cseEntity cseform) {
		repo.save(cseform);
		return "redirect:/cse/display";	
	}
	@GetMapping("/cse/display")
	public String displaydata(Model model) {
		List<cseEntity> data = (List<cseEntity>)repo.findAll();
		model.addAttribute("info",data);
		return "display";
	}
}