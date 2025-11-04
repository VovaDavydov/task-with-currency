import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] allWords = {
                "игра", "программа", "здание", "объект", "класс",
                "переменная", "массив", "сервер", "метод", "компилятор"
        };

        System.out.println("**ТРЕНАЖЕР СКОРОСТИ ПЕЧАТИ**");
        System.out.println("Ваша задача: напечатать 5 слов как можно быстрее");
        System.out.println("Лимит времени: 60 секунд");
        System.out.println("Нажмите Enter чтобы начать...");
        scanner.nextLine();

        List<String> selectedWords = new ArrayList<>();
        List<Integer> usedIndexes = new ArrayList<>();

        while(selectedWords.size() < 5) {
            int index = random.nextInt(allWords.length);
            if(!usedIndexes.contains(index)) {
                selectedWords.add(allWords[index]);
                usedIndexes.add(index);
            }
        }

        System.out.println("\n**ПОЕХАЛИ!**\n");

        int count = 0;
        double startTime = System.currentTimeMillis();

        for(int i = 0; i < 5; i++) {
            String words = selectedWords.get(i);
            System.out.print("Слово " + (i+1) + "/5: " + words + " – ");
            String userInput = scanner.nextLine();

            if(userInput.equals(words)) {
                System.out.println("Верно!");
                count++;
            } else {
                System.out.println("Ошибка! Правильно: " + words);
            }
        }

        double endTime = System.currentTimeMillis();
        double totalTime = (endTime - startTime) / 1000.0;

        System.out.println("\n---\n===РЕЗУЛЬТАТЫ===");
        System.out.printf("Время: %.3f секунд\n", totalTime);
        System.out.println("Правильных слов: " + count + "/5");

        double percent = (count * 100.0) / 5;
        System.out.printf("Точность: %.0f%%\n", percent);

        int totalChars = 0;
        for(String word : selectedWords) {
            totalChars += word.length();
        }
        double speed = (totalChars / totalTime) * 60;
        System.out.printf("Скорость: %.0f зн./мин\n", speed);

        System.out.println("\n===ОЦЕНКА===");
        if(percent == 100) {
            System.out.println("* Отлично! Идеальный результат!");
        } else if(percent >= 80) {
            System.out.println("* Хорошо!");
        } else if(percent >= 60) {
            System.out.println("* Нормально!");
        } else {
            System.out.println("* Плохо!");
        }

        System.out.println("\n**РЕКОМЕНДАЦИИ**");
        if(percent == 100) {
            System.out.println("Легенда");
        }
        if(percent < 100) {
            System.out.println("- Сконцентрируйтесь на точности, а не на скорости");
        }
        if(totalTime > 45) {
            System.out.println("- Увеличивайте постепенно скорость печати");
        }
        if(count < 3) {
            System.out.println("- Повторите основы слепой печати");
        }

        System.out.println("\nСпасибо за тренировку! Возвращайтесь для улучшения результатов!");
        scanner.close();
    }
}
