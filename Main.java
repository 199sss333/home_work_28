package kg.attractor.java.task1;

import java.util.Comparator;

public class Main {

    public static void main(String[] args) {


        var cats = Cat.makeCats(20);
        System.out.println("20 котов");
        Printer.print(cats);


        System.out.println("сортировка кошек по породе");
        cats.sort(Comparator.comparing(Cat :: getBreed));
        Printer.print(cats);


        System.out.println("сортировкаа по имени и возрасту");
        cats.sort(Comparator.comparing(Cat :: getName).thenComparingInt(Cat :: getAge));
        Printer.print(cats);
        Cat.Color removeColor = Cat.Color.GINGER;
        System.out.println("удаление всех котов со цветом " + removeColor);

        cats.removeIf(cat -> cat.getColor() == removeColor);
        Printer.print(cats);

        int nameLengthThreshold = 4;

        System.out.println("--- 4. УДАЛЕНИЕ: Все коты с длиной имени БОЛЕЕ ИЛИ РАВНОЙ " + nameLengthThreshold + " ---");

        cats.removeIf(cat -> cat.getName().length() >= nameLengthThreshold);
        Printer.print(cats);
    }

}