# Nutrition Recommendation System

A Java Swing desktop application for calculating and displaying personalized daily nutrition recommendations (calories, carbs, proteins, and fats) based on user profile and activity data.
​

# Features
- User login and simple authentication via AuthService. 
- Dashboard screen to navigate to input, table, logout, and exit actions.
- Input form to enter gender, age, height, weight, meal frequency, and physical exercise level.
- Automatic calculation of BMR and macronutrient targets using CalculatorService.
- CSV storage and loading of nutrition data through CSVService and user_nutritional_data.csv.
- Table view to display stored user nutrition records in a Swing table.

# Project Structure

**Key files and packages:**

- **ui/MainFrame.java**

     Main application window using CardLayout to switch between screens: LOGIN, DASHBOARD, INPUT, TABLE.
​

- **ui/screens/LoginScreen.java**

     Login form UI, uses AuthService for credential validation and then shows the dashboard screen.
​

- **ui/screens/DashboardScreen.java**

     Menu-style dashboard with buttons for Input Data, View Table, Logout, and Exit.
​

- **ui/screens/InputScreen.java**

     Form for entering user profile and activity data.

     Calls CalculatorService to compute BMR and macro recommendations and then saves them through CSVService.

- **ui/screens/TableScreen.java**

     Loads data from user_nutritional_data.csv and displays it in a Swing table.
​
- **service/CalculatorService.java**

     Contains methods to calculate BMR and recommended carbs, proteins, fats, and calories.

- **service/CSVService.java**

     Handles reading and writing of records to user_nutritional_data.csv.
​
- **service/AuthService.java**

     Simple authentication logic used by LoginScreen.

- **model/NutritionData.java, model/UserProfile.java**

     Data models representing user input and calculated nutrition values.

- **user_nutritional_data.csv**

     Dataset containing columns: Gender, Age, Daily meals frequency, Physical exercise, Height, Weight, BMR, Carbs, Proteins, Fats, Calories.
​

# Requirements
- JDK 8 or higher
- Any Java-compatible IDE (IntelliJ IDEA, Eclipse, NetBeans) or command-line build tools
- Swing is part of the standard JDK; no external UI dependencies are required.
​

# How to Run
1. Clone or download the project source.
2. Open the project in your IDE or compile from the command line.
3. Ensure the package structure matches the source files (for example ui, ui.screens, service, model).
4. Make sure user_nutritional_data.csv is available on the classpath or in the expected working directory used by CSVService.
5. Run the MainFrame class to start the application.
​

# How To Use

1. Start the app and log in using the credentials configured in AuthService.
2. From the dashboard, select Input Data to enter user information and generate nutrition recommendations.
3. After saving, go to View Table to review all stored records from the CSV file.
4. Use Logout to return to the login screen or Exit to close the application.
   
​

# Notes
- The CSV file format must match the columns expected by CSVService and TableScreen.
- You can extend the system by adding validation, more detailed activity levels, or integration with other data sources using the existing service and model structure.
