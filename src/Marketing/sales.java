package Marketing;

import General.employee;

public class sales extends employee {

    public sales(int id, String name, double basic) {
        super(id, name, basic);
    }

    // Method to calculate travelling allowance (5% of total earning)
    public double tallowance() {
        return 0.05 * earnings();
    }

    // Method to calculate total earning including TA
    public double totalEarning() {
        return earnings() + tallowance();
    }
}
