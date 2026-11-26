package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;

//O controller precisa ser um servlet, mas o spring da um jeitinho de fazer acontecer

@Controller
public class UserController {
	
	@Autowired
	private UserRepository userRepo;
	
	//E se o mapeamento for duplicado ? Eclipse avisa 
	@GetMapping("/users") //simplificação, o metodo e a url na mesma linha
	public String listUsers(Model model) {
		List<User> users = userRepo.findAll(); //Esse metodo é definido pela jparepository
		
		model.addAttribute("usuariosList", users);
		return "usuarios"; //praticamente um rd para a pagina users
	}
	
	@GetMapping("/users/form")
	public String userForm() {
		return "user_form";
	}
}
