import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class NutritionSwingApp extends JFrame {

    private JTextField nameField, ageField, heightField, weightField, activityField;
    private JComboBox<String> genderCombo;
    private JLabel resultLabel, avgLabel;
    private JTable table;
    private DefaultTableModel model;

    private final String FILE = "nutrition_profiles.csv";

    public NutritionSwingApp() {
        setTitle("Nutrition Recommendation System");
        setSize(1000,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== INPUT PANEL =====
        JPanel input = new JPanel(new GridLayout(6,2,10,10));
        input.setBorder(BorderFactory.createTitledBorder("User Input"));

        nameField = new JTextField();
        genderCombo = new JComboBox<>(new String[]{"Male","Female"});
        ageField = new JTextField();
        heightField = new JTextField();
        weightField = new JTextField();
        activityField = new JTextField();

        input.add(new JLabel("Name")); input.add(nameField);
        input.add(new JLabel("Gender")); input.add(genderCombo);
        input.add(new JLabel("Age")); input.add(ageField);
        input.add(new JLabel("Height (cm)")); input.add(heightField);
        input.add(new JLabel("Weight (kg)")); input.add(weightField);
        input.add(new JLabel("Workout / Week")); input.add(activityField);

        // ===== BUTTONS =====
        JButton calcBtn = new JButton("Add / Calculate");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        JPanel btnPanel = new JPanel(new GridLayout(1,3,10,10));
        btnPanel.add(calcBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);

        // ===== TABLE =====
        model = new DefaultTableModel(new String[]{
                "Name","Gender","Age","Height","Weight","Activity",
                "BMR","TDEE","Protein","Carbs","Fat"
        },0);

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // ===== LABELS =====
        resultLabel = new JLabel("Result: --");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        avgLabel = new JLabel("Average Dataset: --");
        avgLabel.setFont(new Font("Arial", Font.BOLD, 14));
        avgLabel.setForeground(Color.BLUE);

        // ===== LAYOUT =====
        JPanel top = new JPanel(new BorderLayout(10,10));
        top.add(input, BorderLayout.CENTER);
        top.add(btnPanel, BorderLayout.SOUTH);

        JPanel bottom = new JPanel(new GridLayout(2,1));
        bottom.add(resultLabel);
        bottom.add(avgLabel);

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        calcBtn.addActionListener(e -> addData());
        updateBtn.addActionListener(e -> updateData());
        deleteBtn.addActionListener(e -> deleteData());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if(r != -1){
                    nameField.setText(model.getValueAt(r,0).toString());
                    genderCombo.setSelectedItem(model.getValueAt(r,1).toString());
                    ageField.setText(model.getValueAt(r,2).toString());
                    heightField.setText(model.getValueAt(r,3).toString());
                    weightField.setText(model.getValueAt(r,4).toString());
                    activityField.setText(model.getValueAt(r,5).toString());
                }
            }
        });

        loadCSV();
        calculateAverage();
        setVisible(true);
    }

    // ===== CALCULATION CORE =====
    private Object[] calculateRow() throws Exception {

        String name = nameField.getText();
        String gender = genderCombo.getSelectedItem().toString();
        int age = Integer.parseInt(ageField.getText());
        double height = Double.parseDouble(heightField.getText());
        double weight = Double.parseDouble(weightField.getText());
        int activity = Integer.parseInt(activityField.getText());

        double bmr = gender.equals("Male")
                ? 10*weight + 6.25*height - 5*age + 5
                : 10*weight + 6.25*height - 5*age - 161;

        double factor = activity <= 2 ? 1.375 : activity <= 4 ? 1.55 : 1.725;
        double tdee = bmr * factor;

        double protein = weight * 1.6;
        double fat = (tdee * 0.25) / 9;
        double carbs = (tdee - (protein*4 + fat*9)) / 4;

        resultLabel.setText("TDEE: " + round(tdee) + " kcal");

        return new Object[]{
                name, gender, age, height, weight, activity,
                round(bmr), round(tdee),
                round(protein), round(carbs), round(fat)
        };
    }

    // ===== CRUD =====
    private void addData() {
        try {
            model.addRow(calculateRow());
            saveCSV();
            calculateAverage();
        } catch(Exception e){
            JOptionPane.showMessageDialog(this,"Invalid input");
        }
    }

    private void updateData() {
        int r = table.getSelectedRow();
        if(r == -1) return;

        try {
            Object[] row = calculateRow();
            for(int i=0;i<row.length;i++){
                model.setValueAt(row[i], r, i);
            }
            saveCSV();
            calculateAverage();
        } catch(Exception e){
            JOptionPane.showMessageDialog(this,"Invalid input");
        }
    }

    private void deleteData() {
        int r = table.getSelectedRow();
        if(r != -1){
            model.removeRow(r);
            saveCSV();
            calculateAverage();
        }
    }

    // ===== CSV =====
    private void saveCSV() {
        try(BufferedWriter w = new BufferedWriter(new FileWriter(FILE))){
            for(int i=0;i<model.getRowCount();i++){
                for(int j=0;j<model.getColumnCount();j++){
                    w.write(model.getValueAt(i,j).toString());
                    if(j < model.getColumnCount()-1) w.write(",");
                }
                w.newLine();
            }
        } catch(IOException e){}
    }

    private void loadCSV() {
        File f = new File(FILE);
        if(!f.exists()) return;

        try(BufferedReader r = new BufferedReader(new FileReader(f))){
            String line;
            while((line=r.readLine())!=null){
                model.addRow(line.split(","));
            }
        } catch(IOException e){}
    }

    // ===== AVERAGE =====
    private void calculateAverage() {
        if(model.getRowCount() == 0) return;

        double bmr=0,tdee=0,p=0,c=0,f=0;
        int n = model.getRowCount();

        for(int i=0;i<n;i++){
            bmr += Double.parseDouble(model.getValueAt(i,6).toString());
            tdee += Double.parseDouble(model.getValueAt(i,7).toString());
            p += Double.parseDouble(model.getValueAt(i,8).toString());
            c += Double.parseDouble(model.getValueAt(i,9).toString());
            f += Double.parseDouble(model.getValueAt(i,10).toString());
        }

        avgLabel.setText(String.format(
                "Average → BMR: %.1f | TDEE: %.1f | Protein: %.1f | Carbs: %.1f | Fat: %.1f",
                bmr/n, tdee/n, p/n, c/n, f/n
        ));
    }

    private double round(double v){
        return Math.round(v*10)/10.0;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NutritionSwingApp::new);
    }
}
