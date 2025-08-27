package com.devtalles.junit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MessageService messageService = new MessageService();
        String message =  messageService.greet("Equipo");
        System.out.println(message);
    }
}