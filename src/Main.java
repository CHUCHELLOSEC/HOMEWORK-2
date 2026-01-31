public class Main {
    public static void main(String[] args) {
        // Задача 1 correct
        System.out.println("Задача 1:");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;

        System.out.println("dog = " + dog);
        System.out.println("cat = " + cat);
        System.out.println("paper = " + paper);

        // Задача 2 correct
        System.out.println("\nЗадача 2:");
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;

        System.out.println("dog после увеличения = " + dog);
        System.out.println("cat после увеличения = " + cat);
        System.out.println("paper после увеличения = " + paper);

        // Задача 3 correct
        System.out.println("\nЗадача 3:");
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;

        System.out.println("dog после уменьшения = " + dog);
        System.out.println("cat после уменьшения = " + cat);
        System.out.println("paper после уменьшения = " + paper);

        // Задача 4 correct
        System.out.println("\nЗадача 4:");
        var friend = 19;
        System.out.println("friend = " + friend);

        friend = friend + 2;
        System.out.println("friend после увеличения на 2 = " + friend);

        friend = friend / 7;
        System.out.println("friend после деления на 7 = " + friend);

        // Задача 5 correct
        System.out.println("\nЗадача 5:");
        var frog = 3.5;
        System.out.println("frog = " + frog);

        frog = frog * 10;
        System.out.println("frog после умножения на 10 = " + frog);

        frog = frog / 3.5;
        System.out.println("frog после деления на 3.5 = " + frog);

        frog = frog + 4;
        System.out.println("frog после добавления 4 = " + frog);

        // Задача 6 correct
        System.out.println("\nЗадача 6:");
        var boxer1Weight = 78.2;
        var boxer2Weight = 82.7;

        var totalWeight = boxer1Weight + boxer2Weight;
        var weightDifference = boxer2Weight - boxer1Weight;

        System.out.println("Общая масса двух бойцов: " + totalWeight + " кг");
        System.out.println("Разница между массами бойцов: " + weightDifference + " кг");

        // Задача 7 correct
        System.out.println("\nЗадача 7:");
        var remainder = boxer2Weight % boxer1Weight;
        System.out.println("Остаток от деления между двумя весами: " + remainder + " кг");

        // Задача 8 correct
        System.out.println("\nЗадача 8:");
        var totalHours = 640;
        var hoursPerEmployee = 8;
        var employees = totalHours / hoursPerEmployee;

        System.out.println("Всего работников в компании — " + employees + " человек");

        var additionalEmployees = 94;
        var totalEmployees = employees + additionalEmployees;
        var newTotalHours = totalEmployees * hoursPerEmployee;

        System.out.println("Если в компании работает " + totalEmployees + " человек, " +
                "то всего " + newTotalHours + " часов работы может быть поделено между сотрудниками");
    }
}