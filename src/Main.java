import domains.Bootcamp;
import domains.Courses;
import domains.Developer;
import domains.Mentorships;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Courses curso = new Courses("Introdução à lógica de Programação", "MAC100", "Introdução aos tópicos relacionados à lógica de programação (Usando Roblox)", 20);
        Courses curso1 = new Courses("Introdução aos Algorítimos", "MAC101", "Introdução aos algorítimos mais básicos como os de busca e ordenação // Notação Big-O", 50);
        System.out.println(curso);
        System.out.println(curso1);
        Mentorships mentoria1 = new Mentorships("Evitando furadas", "Como evitar safados piramideiros querendo sugar seu dinheiro", LocalDate.of(2025, 5, 6));
        System.out.println(mentoria1);

        // Create 3 developers
        Developer dev1 = new Developer("João");
        Developer dev2 = new Developer("Maria");
        System.out.println(dev1);
        System.out.println(dev2);

        // Creating a basic bootcamp
        Bootcamp boot = new Bootcamp("O começo do caminho", "Aqui começa sua jornada no caminho da programação");
        boot.addContent(curso);
        boot.addContent(curso1);
        boot.addContent(mentoria1);

        dev1.enrollBootcamp(boot);
        dev2.enrollBootcamp(boot);

        dev2.progress();
        System.out.println(dev2);
        dev2.progress();
        dev2.progress();
        dev2.progress();
        System.out.println(dev2);
    }
}