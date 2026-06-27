package com.example.dsa_inven;

import com.example.dsa_inven.entity.Item;
import com.example.dsa_inven.exceptions.QuantityInputErrorException;
import com.example.dsa_inven.service.ItemService;
import com.example.dsa_inven.util.UtilityClass;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class DsaInvenApplication {

    private static ConfigurableApplicationContext context;

    private static ItemService itemService;

    private static Scanner sc = new Scanner(System.in);

    private static List<Item> itemList = new ArrayList<>();

    private static List<Item> sortedItemList = new ArrayList<>();

    private static boolean trigger = true;

    public static void main(String[] args) {
        context = SpringApplication.run(DsaInvenApplication.class, args);
        itemService = context.getBean(ItemService.class);

        mainMenu();

    }

    private static void mainMenu(){

        boolean check = true;
        int result = 111;

        do {
            itemList = itemService.getAllItems();

            System.out.println("Dear User, Welcome from Akhone Ya");
            System.out.println("==============================================");
            System.out.println("Please select an option");
            System.out.println("1. Show Item List from Inventory");
            System.out.println("2. Add Item to Inventory");
            System.out.println("3. Search Item from Inventory");
            System.out.println("69. Exit");
            System.out.println("==============================================");
            System.out.print("Your option: ");

            try{
                result = sc.nextInt();
            }catch (InputMismatchException e){
                sc.nextLine();
                System.out.println("Please enter valid option!");
                continue;
            }

            if(result == 1){
                showInventoryList();
            }else if (result == 2){
                addItemToInventory();
            }else if (result == 3){
                searchItem();
            }else if(result == 69){
                check = false;
            }else {
                System.out.println("The option isn't valid! Try Again!");
            }

        }while(check);

    }

    private static void addItemToInventory(){
        Item newItem = getItemInput();
        if(newItem != null){
            itemService.addItem(newItem);
        }
    }

    private static void showInventoryList(){

        boolean check = true;

        inventoryFormat(itemList);
        do {
            sc.nextLine();
            System.out.println("You want to sort item or exit to main menu? (S/M)");
            System.out.print("Your option: ");
            String result = sc.nextLine();
            if(result.equalsIgnoreCase("s")){
                check = false;
                sortItemList();
            }else if(result.equalsIgnoreCase("m")){
                check = false;
                return;
            }else {
                System.out.println("The option isn't valid! Try Again!");
            }
        }while (check);
    }

    private static void searchItem(){
        int result = 0;
        sc.nextLine();
        System.out.println("=====================================================");
        System.out.println("With which property you want to search?");
        System.out.println("1. ID");
        System.out.println("2. Item Name");
        System.out.println("3. Category");
        System.out.print("Your option: ");
        try{
            result = sc.nextInt();

        }catch (InputMismatchException e){

        }
        System.out.println("======================================================");
        if(result == 1){
            System.out.println("Enter id to search item");
            System.out.print("Your option: ");
            try{
                int id = sc.nextInt();
                List<Item> foundItem = UtilityClass.searchItemById(id,itemList);
                if(foundItem.size() > 0){
                    for (Item item : foundItem){
                        itemFormat(item);
                    }
                }else{
                    System.out.println("Your item is not found!");
                }
            }catch (InputMismatchException e){
                System.out.println("You can't enter invalid input for ID");
            }
            sc.nextLine();
            System.out.println("Search Again? (y/n)");
            System.out.print("Your Option: ");
            String answer = sc.nextLine();
            if(answer.equalsIgnoreCase("y")){
                searchItem();
            }
        }else if(result == 2){
            System.out.println("Enter item name to search item");
            sc.nextLine();
            System.out.print("Your option: ");
            String name = sc.nextLine();
            List<Item> foundItem = UtilityClass.searchItemByName(name,itemList);
            if(foundItem.size() > 0){
                for (Item item : foundItem){
                    itemFormat(item);
                }
            }else{
                System.out.println("Your item is not found!");
            }
            sc.nextLine();
            System.out.println("Search Again? (y/n)");
            System.out.print("Your Option: ");
            String answer = sc.nextLine();
            if(answer.equalsIgnoreCase("y")){
                searchItem();
            }
        }else if(result == 3){
            System.out.println("Enter category to search item");
            sc.nextLine();
            System.out.print("Your option: ");
            String category = sc.nextLine();
            List<Item> foundItem = UtilityClass.searchItemByCategory(category,itemList);
            if(foundItem.size() >0){
                for (Item item : foundItem){
                    itemFormat(item);
                }
            }else{
                System.out.println("Your item is not found!");
            }
            System.out.println("Search Again? (y/n)");
            System.out.print("Your Option: ");
            String answer = sc.nextLine();
            if(answer.equalsIgnoreCase("y")){
                searchItem();
            }
        }else{
            System.out.println("The option isn't valid! Try Again!");
            searchItem();
        }
    }

    private static void sortItemList(){
        sortedItemList = UtilityClass.quickSortItems(itemList);
        showSortedList(sortedItemList);
//        System.out.print("Back to main menu or sort by other fields?(y/n)");
//        System.out.println("Your Option: ");
    }

    private static Item getItemInput(){
        Item item = new Item();
        sc.nextLine();
        try{
            System.out.print("Item Name  : ");
            String itemName = sc.nextLine();
            System.out.print("Unit Price : ");
            int unitPrice = sc.nextInt();
            sc.nextLine();
            System.out.print("Quantity   : ");
            int quantity = sc.nextInt();

            sc.nextLine();
            System.out.print("Category   : ");
            String category = sc.nextLine();

            try{
                System.out.println(quantity);
                if(quantity < 0 || unitPrice < 0){
                    throw new QuantityInputErrorException();
                }
            }catch (QuantityInputErrorException e){
                e.showErrorMessage();
                addItemToInventory();
                return null;
            }

            item.setItemName(itemName);
            item.setUnitPrice(unitPrice);
            item.setQuantity(quantity);
            item.setCategory(category);
            return item;
        }catch (InputMismatchException e){
            sc.nextLine();
            System.out.println("Invalid Input");
            System.out.println("Try Again? (y/other)");
            System.out.print("Your Option: ");
            String answer = sc.nextLine();
            if(answer.equalsIgnoreCase("y")){
                addItemToInventory();
            }

        }

        return null;

    }

    private static void inventoryFormat(List<Item> itemList){
        for (Item item : itemList){
            System.out.println("==================================");
            System.out.println("| Id         = " + item.getItemId());
            System.out.println("| Name       = " + item.getItemName());
            System.out.println("| Unit Price = " + item.getUnitPrice());
            System.out.println("| Quantity   = " + item.getQuantity());
            System.out.println("| Category   = " + item.getCategory());
            System.out.println("==================================");
        }
    }

    private static void itemFormat(Item item){

        System.out.println("Your item is found!");
        System.out.println("==================================");
        System.out.println("| Id         = " + item.getItemId());
        System.out.println("| Name       = " + item.getItemName());
        System.out.println("| Unit Price = " + item.getUnitPrice());
        System.out.println("| Quantity   = " + item.getQuantity());
        System.out.println("| Category   = " + item.getCategory());
        System.out.println("==================================");

    }

    private static void showSortedList(List<Item> itemList){
        inventoryFormat(itemList);
        System.out.println("Sorted by Name");
        System.out.println("------------------------------------");
    }

}


