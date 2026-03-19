package application;

import entities.FisicPerson;
import entities.JuridicPerson;
import entities.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of tax payers: ");
        int N = sc.nextInt();

        List<Person> list = new ArrayList<>();
        for (int i = 0; i < N; i++) {

            System.out.println("Tax Payer #" + (i + 1) + "data: ");

            System.out.print("Individual or company (PJ / PF): ");
            char ch = sc.next().charAt(1); // vai pegar so o F ou J

            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Anual income: ");
            double annualIncome = sc.nextDouble();

            if (ch == 'F') {
                System.out.print("Helth expenditures: ");
                double healthcustes = sc.nextDouble();

                Person person = new FisicPerson(name, annualIncome, healthcustes);
                list.add(person);
            } else {
                System.out.print("Number of employees: ");
                int numberEmployees = sc.nextInt();

                Person person = new JuridicPerson(name, annualIncome, numberEmployees);
                list.add(person);
            }
        }

        double sum = 0;
        for (Person a : list) {

            System.out.println(a.toString());
            sum += a.tax();
        }

        System.out.println("Total taxes : " + sum);
        sc.close();
    }
}
