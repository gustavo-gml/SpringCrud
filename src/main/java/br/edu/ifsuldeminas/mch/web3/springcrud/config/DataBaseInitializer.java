package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;

@Component
@Transactional //execuçã]o por completo ou nada
public class DataBaseInitializer implements CommandLineRunner {

	
	@Autowired
	private  UserRepository userRepository; //ingessão de dependencia
	
	@Override
	public void run(String... args) throws Exception {
		// Inserir dados no banco de dados
		
		//criando os bancos de dados
		User william = new User();
		william.setName("Willeam martins de Lima");
		william.setEmail("willianwinchesterlima@gmail.com");
		william.setGender("M");
		
		
		User cielo = new User();
		cielo.setName("Naomi Cielo Canales");
		cielo.setEmail("naomi@gmail.com");
		cielo.setGender("F");
		
		
		userRepository.save(william);
		userRepository.save(cielo);
		
		for (User user : userRepository.findAll()) {
			System.out.println(user.getName() + " " + user.getEmail());
		}
	}
	
	
}
