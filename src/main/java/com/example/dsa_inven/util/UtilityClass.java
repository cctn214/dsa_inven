package com.example.dsa_inven.util;

import com.example.dsa_inven.entity.Item;

import java.util.ArrayList;
import java.util.List;

public class UtilityClass {

    public static List<Item> quickSortItems(List<Item> list)
    {
        if (list.size() <= 1)
            return list; // Already sorted

        List<Item> sorted = new ArrayList<Item>();
        List<Item> lesser = new ArrayList<Item>();
        List<Item> greater = new ArrayList<Item>();
        Item pivot = list.get(list.size()-1); // Use last Vehicle as pivot
        for (int i = 0; i < list.size()-1; i++)
        {
            //int order = list.get(i).compareTo(pivot);
            if (list.get(i).getItemName().compareToIgnoreCase(pivot.getItemName()) <= 0)
                lesser.add(list.get(i));
            else
                greater.add(list.get(i));
        }

        lesser = quickSortItems(lesser);
        greater = quickSortItems(greater);

        lesser.add(pivot);
        lesser.addAll(greater);
        sorted = lesser;

        return sorted;
    }

    public static List<Item> searchItemById(int id, List<Item> itemList){
        List<Item> foundItem = new ArrayList<>();
        for (Item item : itemList){
            if (id == item.getItemId()){
                foundItem.add(item);
                return foundItem;
            }
        }
        return null;
    }
    public static List<Item> searchItemByName(String name, List<Item> itemList){
        List<Item> foundItem = new ArrayList<>();
        for (Item item : itemList){
            if (name.equalsIgnoreCase(item.getItemName())){
                foundItem.add(item);
                return foundItem;
            }
        }
        return null;
    }
    public static List<Item> searchItemByCategory(String category, List<Item> itemList){
        List<Item> foundItem = new ArrayList<>();
        for (Item item : itemList){
            if (category.equalsIgnoreCase(item.getCategory())){
                foundItem.add(item);
                return foundItem;
            }
        }
        return null;
    }

}
