package com.darerm1.library;

import java.util.Scanner;

import com.darerm1.library.controller.CommandProcessor;
import com.darerm1.library.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        CommandProcessor processor = new CommandProcessor(library);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите команду (ADD, REMOVE, LIST, FIND, STATS, EXIT):");
        while (true) {
            String input = scanner.nextLine();
            String result = processor.processCommand(input);
            if ("exit".equals(result)) {
                System.out.println("Вы вышли из приложения");
                break;
            }
            System.out.println(result);
        }
        scanner.close();
    }
}
