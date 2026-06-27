package com.example.dsa_inven.dao;

import com.example.dsa_inven.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemDao extends JpaRepository<Item, Integer> {
}
