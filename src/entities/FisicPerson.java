package entities;

public class FisicPerson extends Person {

    private final Double healthcustes;

    public FisicPerson(String name, Double annualIncome, Double healthcustes) {
        super(name, annualIncome);
        this.healthcustes = healthcustes;
    }

    public Double getHealthcustes() {
        return healthcustes;
    }

    @Override
    public double tax() {

        if (getAnnualIncome() < 20000) {
            return getAnnualIncome() * 0.15 - getHealthcustes() * 0.5;

        } else {
            return getAnnualIncome() * 0.25 - getHealthcustes() * 0.5;
        }
    }

    @Override
    public String toString() {
        return getName() + ": $ " + tax() + "\n";
    }
}
