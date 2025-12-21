package services;

import models.UserProfile;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVService {
    private static final String FILE_NAME = "nutrition_profiles.csv";
    private static final String[] COLUMN_NAMES = {
            "Name", "Gender", "Age", "Height", "Weight", "Activity",
            "BMR", "TDEE", "Protein", "Carbs", "Fat"
    };

    public static void saveProfiles(List<UserProfile> profiles) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (UserProfile profile : profiles) {
                writer.write(profile.toCSV());
                writer.newLine();
            }
        }
    }

    public static List<UserProfile> loadProfiles() throws IOException {
        List<UserProfile> profiles = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return profiles;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    profiles.add(UserProfile.fromCSV(line));
                }
            }
        }
        return profiles;
    }

    public static DefaultTableModel loadTableModel() throws IOException {
        DefaultTableModel model = new DefaultTableModel(COLUMN_NAMES, 0);
        List<UserProfile> profiles = loadProfiles();

        for (UserProfile profile : profiles) {
            model.addRow(new Object[]{
                    profile.getName(),
                    profile.getGender(),
                    profile.getAge(),
                    profile.getHeight(),
                    profile.getWeight(),
                    profile.getActivityLevel(),
                    CalculatorService.round(profile.getNutritionData().getBmr()),
                    CalculatorService.round(profile.getNutritionData().getTdee()),
                    CalculatorService.round(profile.getNutritionData().getProtein()),
                    CalculatorService.round(profile.getNutritionData().getCarbs()),
                    CalculatorService.round(profile.getNutritionData().getFat())
            });
        }
        return model;
    }
}