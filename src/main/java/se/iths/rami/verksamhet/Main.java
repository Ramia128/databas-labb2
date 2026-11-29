package se.iths.rami.verksamhet;

import se.iths.rami.verksamhet.model.AccessCard;
import se.iths.rami.verksamhet.model.Department;
import se.iths.rami.verksamhet.model.Person;
import se.iths.rami.verksamhet.model.Skill;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main() {
        Department itStockholm = new Department(1, "IT", "Stockholm");
        Department logistikStockholm = new Department(3, "Logistik", "Stockholm");

        Person chik = new Person(1, "Chik", "Ano", "chik.ano@example.com",
                LocalDate.of(2021, 4, 13), itStockholm);
        Person cecilia = new Person(2, "Cecilia", "Lindström", "cecilia.lindstrom@example.com",
                LocalDate.of(2018, 9, 27), itStockholm);
        Person karl = new Person(3, "Karl", "Svensson", "karl.svensson@example.com",
                LocalDate.of(2016, 3, 1), logistikStockholm);
        Person emilia = new Person(4, "Emilia", "Blohm", "emilia.blohm@example.com",
                LocalDate.of(2025, 11, 13), logistikStockholm);

        chik.setAccessCard(new AccessCard("453200112",
                LocalDate.of(2024, 2, 1), LocalDate.of(2027, 2, 1)));
        cecilia.setAccessCard(new AccessCard("498772984",
                LocalDate.of(2023, 4, 1), LocalDate.of(2026, 4, 1)));
        karl.setAccessCard(new AccessCard("412004872",
                LocalDate.of(2024, 2, 1), LocalDate.of(2027, 2, 1)));

        Skill java = new Skill(1, "Java", "Programmering i Java");
        Skill git = new Skill(2, "Git", "Versionshantering av kod");
        Skill logistics = new Skill(3, "Lagerplanering", "Planering av lager och leveranser");
        Skill projectManagement = new Skill(4, "Projektledning", "Planering av projekt");
        List<Skill> registeredSkills = List.of(java, git, logistics, projectManagement);

        chik.addSkill(java);
        cecilia.addSkill(java);
        cecilia.addSkill(git);
        karl.addSkill(logistics);

        List<Person> people = List.of(chik, cecilia, karl, emilia);

        IO.println("Namn | Avdelning | Kortnummer | Kompetenser");

        for (Person person : people) {
            Department department = person.getDepartment();
            AccessCard card = person.getAccessCard();

            String cardNumber = "Saknas";
            if (card != null) {
                cardNumber = card.getCardNumber();
            }

            String skillNames = "";
            for (Skill skill : person.getSkills()) {
                if (!skillNames.isEmpty()) {
                    skillNames += ", ";
                }
                skillNames += skill.getName();
            }
            if (skillNames.isEmpty()) {
                skillNames = "Saknas";
            }

            IO.println(person.getFirstName() + " " + person.getLastName()
                    + " | " + department.getName() + ", " + department.getLocation()
                    + " | " + cardNumber + " | " + skillNames);
        }

        IO.println("\nCecilias uppgifter");
        IO.println(cecilia.getPersonId() + " | " + cecilia.getFirstName() + " "
                + cecilia.getLastName() + " | " + cecilia.getEmail());
        IO.println("Anställd sedan: " + cecilia.getHireDate());

        Department department = cecilia.getDepartment();
        IO.println("Avdelning: " + department.getName() + ", " + department.getLocation());

        AccessCard card = cecilia.getAccessCard();
        if (card != null) {
            IO.println("Passerkort: " + card.getCardNumber() + " | Utfärdat: "
                    + card.getIssueDate() + " | Giltigt till: " + card.getExpiryDate());
        }

        IO.print("Kompetenser: ");

        String separator = "";
        for (Skill skill : cecilia.getSkills()) {
            IO.print(separator + skill.getName() + " (" + skill.getDescription() + ")");
            separator = ", ";
        }

        IO.println("\n\nRegistrerade kompetenser");
        for (Skill skill : registeredSkills) {
            IO.println(skill.getName());
        }
    }
}