package entities;

public class JuridicPerson extends Person {

    private final Integer numberEmployees;

    public JuridicPerson(String name, Double annualIncome, Integer numberEmployees) {
        super(name, annualIncome);
        this.numberEmployees = numberEmployees;
    }

    @Override
    public double tax() {

        if (numberEmployees < 10) {
            return getAnnualIncome() * 0.16;
        } else {
            return getAnnualIncome() * 0.14;
        }
    }

    @Override
    public String toString() {
        return getName() + ": $ " + tax() + "\n";
    }
}
