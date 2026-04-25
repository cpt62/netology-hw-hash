package com.obmachevsky;

import java.util.*;

public class Main {
    static int totalCostDelivery = 0;
    static Set<String> uniqueCountryDelivery = new HashSet<>();

    public static void main(String[] args) {
        Address address1 = new Address("Russia", "Kolomna");
        Address address2 = new Address("China", "Beijing");
        Address address3 = new Address("Russia", "Vladimir");
        Address address4 = new Address("Belarus", "Minsk");
        Address address5 = new Address("Georgia", "Tbilisi");

        Map<Address, Integer> costPerAddress = new HashMap<>();

        costPerAddress.put(address1, 300);
        costPerAddress.put(address2, 600);
        costPerAddress.put(address3, 900);
        costPerAddress.put(address4, 1200);
        costPerAddress.put(address5, 1500);

        Scanner scanner = new Scanner(System.in);

        String country = null;
        String city = null;
        int weight = 0;
        int currCostDelivery = 0;

        while (true) {
            System.out.println("Заполнение нового заказа.");
            System.out.print("Введите страну: ");
            if (!(country = scanner.nextLine()).equals("end")) {
                System.out.print("Введите город: ");
                if (!(city = scanner.nextLine()).equals("end")) {
                    Address currAddrOrder = new Address(country, city);
                    if (costPerAddress.containsKey(currAddrOrder)) {
                        while (true) {
                            System.out.print("Введите вес (кг): ");
                            try {
                                weight = Integer.parseInt(scanner.nextLine());
                            } catch (NumberFormatException numberFormatException) {
                                System.out.println("Вы ввели некорректный вес! Повторите попытку");
                                continue;
                            }
                            if (weight <= 0) {
                                System.out.println("Вы ввели некорректный вес! Повторите попытку");
                                continue;
                            }
                            break;
                        }
                        currCostDelivery = costPerAddress.get(currAddrOrder) * weight;
                        uniqueCountryDelivery.add(country);
                        System.out.println("Стоимость доставки составит: " + currCostDelivery);
                        System.out.println("Общая стоимость всех доставок: " + (totalCostDelivery += currCostDelivery));
                        System.out.println("Количество уникальных стран с оформленными доставками: " + uniqueCountryDelivery.size());
                        System.out.println();
                    } else {
                        System.out.println("Доставки по этому адресу нет");
                        System.out.println();
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        scanner.close();
    }
}
