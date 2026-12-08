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

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Purchase;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.InstrumentRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.PurchaseRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.validation.Valid;

@Controller
public class PurchaseController {

	@Autowired
	private PurchaseRepository purchaseRepository;

	@Autowired
	private InstrumentRepository instrumentRepository;

	@Autowired
	private UserRepository userRepository;

	@GetMapping("/purchases")
	public String listPurchases(Model model) {
		List<Purchase> purchases = purchaseRepository.findAll();
		model.addAttribute("purchasesList", purchases);
		return "compras";
	}

	@GetMapping("/purchases/form")
	public String purchaseForm(@ModelAttribute("purchase") Purchase purchase, Model model) {
		carregarListasAuxiliares(model);
		return "compra_form";
	}

	@PostMapping("/purchases/save")
	public String savePurchase(@Valid @ModelAttribute("purchase") Purchase purchase,
			BindingResult validationResults, Model model) {

		if (validationResults.hasErrors()) {
			carregarListasAuxiliares(model);
			return "compra_form";
		}

		purchaseRepository.save(purchase);
		return "redirect:/purchases";
	}

	@GetMapping("/purchases/update/{id}")
	public String updatePurchase(@PathVariable("id") Integer id, Model model) {
		Optional<Purchase> optPurchase = purchaseRepository.findById(id);

		if (optPurchase.isEmpty()) {
			throw new IllegalArgumentException("Compra inválida.");
		}

		model.addAttribute("purchase", optPurchase.get());
		carregarListasAuxiliares(model);
		return "compra_form";
	}

	@GetMapping("/purchases/delete/{id}")
	public String deletePurchase(@PathVariable("id") Integer id) {
		Optional<Purchase> optPurchase = purchaseRepository.findById(id);

		if (optPurchase.isEmpty()) {
			throw new IllegalArgumentException("Compra inválida.");
		}

		purchaseRepository.delete(optPurchase.get());
		return "redirect:/purchases";
	}

	private void carregarListasAuxiliares(Model model) {
		model.addAttribute("instrumentsList", instrumentRepository.findAll());
		model.addAttribute("usersList", userRepository.findAll());
	}
}