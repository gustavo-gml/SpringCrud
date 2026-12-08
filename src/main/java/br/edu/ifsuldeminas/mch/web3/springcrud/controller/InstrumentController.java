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

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Instrument;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.InstrumentRepository;
import jakarta.validation.Valid;

@Controller
public class InstrumentController {

	@Autowired
	private InstrumentRepository instrumentRepository;

	@GetMapping("/instruments")
	public String listInstruments(Model model) {
		List<Instrument> instruments = instrumentRepository.findAll();
		model.addAttribute("instrumentsList", instruments);
		return "instrumentos";
	}

	@GetMapping("/instruments/form")
	public String instrumentForm(@ModelAttribute("instrument") Instrument instrument) {
		return "instrumento_form";
	}

	@PostMapping("/instruments/save")
	public String saveInstrument(@Valid @ModelAttribute("instrument") Instrument instrument,
			BindingResult validationResults) {

		if (validationResults.hasErrors()) {
			return "instrumento_form";
		}

		instrumentRepository.save(instrument);
		return "redirect:/instruments";
	}

	@GetMapping("/instruments/update/{id}")
	public String updateInstrument(@PathVariable("id") Integer id, Model model) {
		Optional<Instrument> optInstrument = instrumentRepository.findById(id);

		if (optInstrument.isEmpty()) {
			throw new IllegalArgumentException("Instrumento inválido.");
		}

		Instrument instrument = optInstrument.get();
		model.addAttribute("instrument", instrument);
		return "instrumento_form";
	}

	@GetMapping("/instruments/delete/{id}")
	public String deleteInstrument(@PathVariable("id") Integer id) {
		Optional<Instrument> optInstrument = instrumentRepository.findById(id);

		if (optInstrument.isEmpty()) {
			throw new IllegalArgumentException("Instrumento inválido.");
		}

		instrumentRepository.delete(optInstrument.get());
		return "redirect:/instruments";
	}
}