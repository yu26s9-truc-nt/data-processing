package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.pluralsight.Person;

public class Program {
    public static Scanner scanner = new Scanner(System.in);

    public static void searchByName(List<Person> people) {
        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine().trim();

        List<Person> foundPeople = new ArrayList<>();

        for (Person person : people) {
            if (person.getFirstName().toLowerCase().contains(searchName.toLowerCase()) || person.getLastName().toLowerCase().contains(searchName.toLowerCase())) {
                foundPeople.add(person);
            }
        }

        System.out.println("\nSearch results:");
        if (foundPeople.isEmpty()) {
            System.out.println("No matching people found.");
        } else {
            for (Person person : foundPeople) {
                System.out.println(person.getFirstName() + " " + person.getLastName());
            }
        }
    }

    public static void processAge(List<Person> people) {
        int totalAge = 0;
        int oldestAge = people.get(0).getAge();
        int youngestAge = people.get(0).getAge();

        for (Person person : people) {
            int age = person.getAge();
            totalAge += age;

            if (age > oldestAge) {
                oldestAge = age;
            }

            if (age < youngestAge) {
                youngestAge = age;
            }
        }

        double averageAge = (double) totalAge / people.size();

        System.out.printf("\nAverage age: %.1f\n", averageAge);
        System.out.println("Oldest age: " + oldestAge);
        System.out.println("Youngest age: " + youngestAge);
    }
    
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>(List.of(
            new Person("Alice", "Johnson", 28),
            new Person("Bob", "Smith", 35),
            new Person("Charlie", "Brown", 19),
            new Person("Diana", "Prince", 42),
            new Person("Ethan", "Hunt", 31),
            new Person("Fiona", "Apple", 46),
            new Person("George", "Washington", 67),
            new Person("Hannah", "Montana", 24),
            new Person("Isaac", "Newton", 84),
            new Person("Julia", "Roberts", 56)
        ));

        searchByName(people);
        processAge(people);
    }
}
