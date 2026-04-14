package com.alain.contacts.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alain.contacts.model.TeleNetwork;

@Repository
public interface TeleNetworkRepository extends JpaRepository<TeleNetwork, Integer> {
}