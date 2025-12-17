import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String[] products = {"Молоко", "Хлеб", "Гречневая крупа"};
        int[] prices = {50, 14, 80};


        int[] cart = new int[products.length];


        int totalSum = 0;

        Scanner scanner = new Scanner(System.in);


        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }

        System.out.println("\nВыберите товар и количество или введите end");


        while (true) {
            String input = scanner.nextLine();


            if (input.equals("end")) {
                break;
            }


            String[] parts = input.split(" ");


            if (parts.length != 2) {
                System.out.println("Неверный формат ввода. Введите номер товара и количество через пробел");
                continue;
            }

            try {

                int productNumber = Integer.parseInt(parts[0]) - 1;
                int productCount = Integer.parseInt(parts[1]);


                if (productNumber < 0 || productNumber >= products.length) {
                    System.out.println("Неверный номер товара. Введите число от 1 до " + products.length);
                    continue;
                }


                if (productCount <= 0) {
                    System.out.println("Количество должно быть положительным числом");
                    continue;
                }


                cart[productNumber] += productCount;


                int productPrice = prices[productNumber];
                totalSum += productPrice * productCount;

                System.out.println("Товар добавлен в корзину");

            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода. Введите два числа через пробел");
                continue;
            }

            System.out.println("\nВыберите товар и количество или введите end");
        }


        System.out.println("\nВаша корзина:");

        boolean isEmpty = true;
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                isEmpty = false;
                int productTotal = cart[i] * prices[i];
                System.out.println(products[i] + " " + cart[i] + " шт " +
                        prices[i] + " руб/шт " + productTotal + " руб в сумме");
            }
        }

        if (isEmpty) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println("Итого " + totalSum + " руб");
        }

        scanner.close();
    }
}