package com.eric.wccards.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eric.wccards.entities.Card;
import com.eric.wccards.repositories.CardRepository;

@Service
public class CardService {

	@Autowired
	private CardRepository repository;

	public List<Card> listAll() {
		return repository.findAll();
	}

	public Card findById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Card save(Card card) {
		return repository.save(card);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}
