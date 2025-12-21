package models;

public class NutritionData {
    private double bmr;
    private double tdee;
    private double protein;
    private double carbs;
    private double fat;

    public NutritionData(double bmr, double tdee, double protein, double carbs, double fat) {
        this.bmr = bmr;
        this.tdee = tdee;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    public double getBmr() {
        return Math.round(bmr * 10) / 10.0;
    }

    public double getTdee() {
        return Math.round(tdee * 10) / 10.0;
    }

    public double getProtein() {
        return Math.round(protein * 10) / 10.0;
    }

    public double getCarbs() {
        return Math.round(carbs * 10) / 10.0;
    }

    public double getFat() {
        return Math.round(fat * 10) / 10.0;
    }

    public static NutritionData calculateFromProfile(UserProfile profile) {
        double bmr;
        if (profile.getGender().equalsIgnoreCase("Male")) {
            bmr = 10 * profile.getWeight() + 6.25 * profile.getHeight() - 5 * profile.getAge() + 5;
        } else {
            bmr = 10 * profile.getWeight() + 6.25 * profile.getHeight() - 5 * profile.getAge() - 161;
        }

        double activityFactor;
        int activity = profile.getActivityLevel();

        if (activity <= 2) {
            activityFactor = 1.375;
        } else if (activity <= 4) {
            activityFactor = 1.55;
        } else {
            activityFactor = 1.725;
        }

        double tdee = bmr * activityFactor;
        double protein = profile.getWeight() * 1.6;
        double fat = (tdee * 0.25) / 9;
        double carbs = (tdee - (protein * 4 + fat * 9)) / 4;

        return new NutritionData(bmr, tdee, protein, carbs, fat);
    }
}