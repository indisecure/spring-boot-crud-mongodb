package indi.mongodb_with_spring_boot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import indi.mongodb_with_spring_boot.model.Laptop;
import indi.mongodb_with_spring_boot.service.LaptopService;

@Controller
public class LaptopController {
	@Autowired
	private LaptopService service;

	@GetMapping("/laptops")
	public String listLaptops(Model model) {
		List<Laptop> laptops = service.findAll();
		model.addAttribute("data", laptops);
		return "laptops";
	}

	@GetMapping("/laptops/new")
	public String showNewLaptopForm(Model model) {
		model.addAttribute("laptop", new Laptop());
		return "new_laptop";
	}

	@GetMapping("/laptops/edit/{id}")
	public String showEditLaptopForm(@PathVariable("id") String id, Model model) {
		Laptop laptop = service.findById(id);
		model.addAttribute("laptop", laptop);
		return "edit_laptop";
	}

	@PostMapping("/laptops")
	public String saveLaptop(@ModelAttribute Laptop laptop) {
		service.save(laptop);
		return "redirect:/laptops";
	}

	@GetMapping("/laptops/{id}/delete")
	public String deleteLaptop(@PathVariable("id") String id) {
		service.deleteById(id);
		return "redirect:/laptops";
	}
}
