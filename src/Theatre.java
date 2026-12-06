public class Theatre {
    public static void main(String[] args) {

        Actor actor1 = new Actor("Иван", "Иванов", Gender.MALE, 180.5);
        Actor actor2 = new Actor("Пётр", "Петров", Gender.MALE, 175.0);
        Actor actor3 = new Actor("Анна", "Сидорова", Gender.FEMALE, 165.5);

        Director dir1 = new Director("Сергей", "Сергеев", Gender.MALE, 15);
        Director dir2 = new Director("Ольга", "Ольгова", Gender.FEMALE, 8);

        // 2. Создаём спектакли (добавлено время продолжительности, например 120, 180, 150 минут)
        Show regularShow = new Show("Обычная пьеса", dir1, 120);

        Opera opera = new Opera("Травиата", dir2, 180, "Джузеппе Верди",
                "История парижской куртизанки Виолетты Валери.", 40);

        Ballet ballet = new Ballet("Лебединое озеро", dir1, 150, "Пётр Чайковский",
                "Принцесса Одетта превращена в лебедя злым колдуном.", "Мариус Петипа");


        regularShow.addActor(actor1);
        regularShow.addActor(actor2);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor3);

        regularShow.addActor(actor1);

        System.out.println("\n=== ОБЫЧНЫЙ СПЕКТАКЛЬ ===");
        regularShow.printActors();
        System.out.println("\n=== ОПЕРА ===");
        opera.printActors();
        System.out.println("\n=== БАЛЕТ ===");
        ballet.printActors();

        System.out.println("\n--- Замена актёра ---");
        regularShow.replaceActor(actor3, "Петров");
        regularShow.printActors();

        System.out.println("\n--- Попытка замены несуществующего ---");
        opera.replaceActor(actor1, "Сидоров");

        System.out.println();
        opera.printLibretto();
        ballet.printLibretto();
    }
}