package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст построчно. Для окончания ввода введите пустую строку:");
        List<String> lines = new ArrayList<>();
        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }
            lines.add(line);
        }

        if (lines.isEmpty()) {
            System.out.println("Текст не введён.");
            return;
        }

        System.out.print("Введите признак (0 - удалить символ, 1 - вставить символ): ");
        int mode = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        System.out.print("Введите символ: ");
        char ch = scanner.nextLine().charAt(0);

        int k = 0;
        if (mode == 1) {
            System.out.print("Введите позицию k (после какого символа вставлять): ");
            k = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("\nРезультат обработки:");
        for (String line : lines) {
            String result;
            if (mode == 0) {
                // удалить все вхождения символа
                result = line.replace(String.valueOf(ch), "");
            } else {
                // вставить символ после k-го символа (если k >= длины строки, не вставлять)
                if (k >= line.length()) {
                    result = line;
                } else {
                    result = line.substring(0, k) + ch + line.substring(k);
                }
            }
            System.out.println(result);
        }

        System.out.println("\nРазработчик: Парамонов С.В.");
        System.out.println("Дата получения: 21.03.2026");
        System.out.println("Дата сдачи: 12.04.2026");
    }
}