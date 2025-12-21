package models;

public class UserProfile {
    private String name;
    private String gender;
    private int age;
    private double height;
    private double weight;
    private int activityLevel;
    private NutritionData nutritionData;

    public UserProfile(String name, String gender, int age, double height,
                       double weight, int activityLevel) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.activityLevel = activityLevel;
        this.nutritionData = NutritionData.calculateFromProfile(this);
    }

    public String getName() { return name; }
    public String getGender() { return gender; }
    public int getAge() { return age; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public int getActivityLevel() { return activityLevel; }
    public NutritionData getNutritionData() { return nutritionData; }

    public String toCSV() {
        return String.format("%s,%s,%d,%.1f,%.1f,%d,%.1f,%.1f,%.1f,%.1f,%.1f",
                name, gender, age, height, weight, activityLevel,
                nutritionData.getBmr(), nutritionData.getTdee(),
                nutritionData.getProtein(), nutritionData.getCarbs(), nutritionData.getFat());
    }

    public static UserProfile fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        return new UserProfile(
                parts[0], parts[1], Integer.parseInt(parts[2]),
                Double.parseDouble(parts[3]), Double.parseDouble(parts[4]),
                Integer.parseInt(parts[5])
        );
    }
}