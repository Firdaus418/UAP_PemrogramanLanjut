package services;

import javax.swing.table.DefaultTableModel;

public class CalculatorService {

    public static String calculateAverage(DefaultTableModel model) {
        if (model.getRowCount() == 0) return "No data available";

        double bmr = 0, tdee = 0, p = 0, c = 0, f = 0;
        int n = model.getRowCount();

        for (int i = 0; i < n; i++) {
            bmr += Double.parseDouble(model.getValueAt(i, 6).toString());
            tdee += Double.parseDouble(model.getValueAt(i, 7).toString());
            p += Double.parseDouble(model.getValueAt(i, 8).toString());
            c += Double.parseDouble(model.getValueAt(i, 9).toString());
            f += Double.parseDouble(model.getValueAt(i, 10).toString());
        }

        return String.format(
                "Average → BMR: %.1f | TDEE: %.1f | Protein: %.1f | Carbs: %.1f | Fat: %.1f",
                bmr / n, tdee / n, p / n, c / n, f / n
        );
    }

    public static double round(double value) {
        return Math.round(value * 10) / 10.0;
    }
}