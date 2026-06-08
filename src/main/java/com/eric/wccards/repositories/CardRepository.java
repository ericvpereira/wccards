package com.eric.wccards.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eric.wccards.entities.Card;

public interface CardRepository extends JpaRepository<Card, Long> {

}
