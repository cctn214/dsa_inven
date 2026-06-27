package com.example.dsa_inven.service;

import com.example.dsa_inven.dao.ItemDao;
import com.example.dsa_inven.entity.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemDao itemDao;

    @Transactional
    public void addItem(Item item){
        itemDao.save(item);
    }

    public List<Item> getAllItems(){
        return itemDao.findAll();
    }

    public Item getItemById(int id){
        return itemDao.getById(id);
    }
}
