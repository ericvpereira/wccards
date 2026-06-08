package com.eric.wccards.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eric.wccards.entities.Card;
import com.eric.wccards.services.CardService;

@RestController
@RequestMapping("/cards")
public class CardController {

	@Autowired
	private CardService service;

	@GetMapping
	public List<Card> list() {
		return service.listAll();
	}

	@GetMapping("/{id}")
	public Card FindById(@PathVariable Long id) {
		return service.findById(id);
	}

	@PostMapping
	public Card save(@RequestBody Card card) {
		return service.save(card);
	}

	@PutMapping("/{id}")
	public Card update(@PathVariable Long id, @RequestBody Card card) {
		card.setId(id);
		return service.save(card);
	}

	@DeleteMapping("/{id}")
	public void delete(Long id) {
		service.delete(id);
	}

}
