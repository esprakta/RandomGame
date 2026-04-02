import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random(); //создание генератора случайных чисел

        int bestAttempts = Integer.MAX_VALUE; //это лучший результат
        boolean playAgain = true;

        System.out.println("Добро пожаловать в игру 'Кинуть кости' !");

        while (playAgain) {
            int secretNumber = random.nextInt(100) + 1; //метод, который выдает случайное число
            int currentAttempts = 0; //количество попыток
            boolean isGuessed = false; //это переключатель (Угадано или не угадано) false-еще не угадал
            System.out.println("Я загадал число от 1 до 100. Отгадай какое!");


            while (!isGuessed) {

                System.out.println("Введите число: ");
                String userInput = scanner.nextLine(); //Читаем строку. Сканирует всю строку. Всю линию.
                if (userInput.equalsIgnoreCase("RESULT")) {
                    System.out.println("===СТАТИСТИКА===");
                    System.out.println("Сделано попыток в этой игре: " + currentAttempts);
                    System.out.println("Лучший результат: " + (bestAttempts == Integer.MAX_VALUE ? "ещё нет" : bestAttempts + " попыток"));
                    System.out.println("=================");
                    continue; //пропускает код ниже
                }

                int userNumber;
                try {
                    userNumber = Integer.parseInt(userInput);//превращаем текст в число
                } catch (NumberFormatException e) {
                    //если произошла ошибка, то выдает вот это
                    System.out.println("Ошибка: можно вводить только числа или RESULT");
                    continue;
                }
                currentAttempts++;

                if (userNumber == secretNumber) { //сравниваем число пользователя и число компа
                    System.out.println("Поздравляю вы Угадали число! " + secretNumber);

                    System.out.println("количество попыток " + currentAttempts);
                    isGuessed = true;

                    if (currentAttempts < bestAttempts) {
                        bestAttempts = currentAttempts;
                        System.out.println("Это твой новый рекорд!");
                    }

                } else if (userNumber < secretNumber) { //меньше ли число пользователя чем у компа
                    System.out.println("Я сам в шоке, но, загаданное число больше, брат");
                } else {
                    System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
                }
            }
            System.out.println("Хочешь сыграть еще раз? (да/нет)");
            String answer = scanner.nextLine();
            if (!answer.equalsIgnoreCase("да") && !answer.equalsIgnoreCase("yes")) { //перевод: если ответ не равен да -!-
                playAgain = false;
            }
        }
        System.out.println("Спасибо за игру, пока!");
        scanner.close();
    }
}



