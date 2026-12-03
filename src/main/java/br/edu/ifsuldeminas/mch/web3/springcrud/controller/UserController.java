package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.validation.Valid;

//O controller precisa ser um servlet, mas o spring da um jeitinho de fazer acontecer

@Controller
public class UserController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private AddressRepository addresRepo;
	
	//E se o mapeamento for duplicado ? Eclipse avisa 
	@GetMapping("/users") //simplificação, o metodo e a url na mesma linha
	public String listUsers(Model model) {
		List<User> users = userRepo.findAll(); //Esse metodo é definido pela jparepository
		
		model.addAttribute("usuariosList", users);
		return "usuarios"; //praticamente um rd para a pagina users
	}
	
	@GetMapping("/users/form")
	public String userForm(@ModelAttribute("usuario") User user)
	{
		return "user_form";
	}
	
	@PostMapping("/users/save") //valid roda as validações do model
	public String userSave(@Valid @ModelAttribute("usuario") User user, BindingResult bindingResult) { //bindingresult vai como uma expressão do timeleaf
		
		if (bindingResult.hasErrors()) {
			return "user_form";
		}
		
		addresRepo.save(user.getAddress());
		userRepo.save(user);
		
		return "redirect:/users";
	}
	
	@GetMapping("/users/update/{id}") //path variable
	public String userUpdate(@PathVariable("id") Integer id, Model model) {
		
		Optional<User> userOpt = userRepo.findById(id); //Optional é uma forma de mitigar null pointers
		
		
		User user = null;
		if(userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usuário invalido");
		}
			
		model.addAttribute("usuario", user);
			
		return "user_form";
	}
	
	@GetMapping("/users/delete/{id}")
	public String userDelete(@PathVariable("id") Integer id) {
		
		
Optional<User> userOpt = userRepo.findById(id); //Optional é uma forma de mitigar null pointers
		
		
		User user = null;
		if(userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usuário invalido");
		}
		
		userRepo.delete(user);
		

		return "redirect:/users";
	}
}
