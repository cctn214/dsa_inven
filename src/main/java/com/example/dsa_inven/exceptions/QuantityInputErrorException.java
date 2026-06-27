package com.example.dsa_inven.exceptions;

public class QuantityInputErrorException extends Exception{

    public QuantityInputErrorException() {
        super();
    }

    public void showErrorMessage(){
        System.out.println("Quantity and Price" +
                " can't be negative value! Try Again");
    }

}
