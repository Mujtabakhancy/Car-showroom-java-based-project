import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

// Main application class
public class CarShowroomSystem extends JFrame {
    private Admin admin;
    private Buyer buyer;

    public CarShowroomSystem() {
        admin = new Admin();
        buyer = new Buyer();

        setTitle("Car Showroom Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showWelcomeScreen();
    }

    private void showWelcomeScreen() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Welcome to Car Showroom System", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(welcomeLabel, BorderLayout.CENTER);

        JButton continueBtn = new JButton("Continue");
        continueBtn.addActionListener(e -> showLoginScreen());
        mainPanel.add(continueBtn, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        setVisible(true);
    }

    private void showLoginScreen() {
        JPanel loginPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel loginLabel = new JLabel("Login Page", JLabel.CENTER);
        loginLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JButton adminLoginBtn = new JButton("Admin Login");
        JButton buyerLoginBtn = new JButton("Buyer Login");
        JButton buyerSignupBtn = new JButton("Buyer Signup");
        JButton exitBtn = new JButton("Exit");

        adminLoginBtn.addActionListener(e -> adminLogin());
        buyerLoginBtn.addActionListener(e -> buyerLogin());
        buyerSignupBtn.addActionListener(e -> buyer.buyerSignup(this));
        exitBtn.addActionListener(e -> System.exit(0));

        loginPanel.add(loginLabel);
        loginPanel.add(adminLoginBtn);
        loginPanel.add(buyerLoginBtn);
        loginPanel.add(buyerSignupBtn);
        loginPanel.add(exitBtn);

        setContentPane(loginPanel);
        revalidate();
        repaint();
    }

    private void adminLogin() {
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        Object[] message = {
                "Username:", usernameField,
                "Password:", passwordField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Admin Login", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            if (admin.adminLogin(username, password)) {
                admin.mainMenu(this);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid admin username or password.");
            }
        }
    }

    private void buyerLogin() {
        JTextField cnicField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        Object[] message = {
                "CNIC:", cnicField,
                "Password:", passwordField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Buyer Login", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String cnic = cnicField.getText();
            String password = new String(passwordField.getPassword());
            if (buyer.buyerLogin(cnic, password)) {
                buyer.mainMenu(this);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid CNIC or password.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CarShowroomSystem::new);
    }

    // EmployeeInfo class
    static class EmployeeInfo {
        String name;
        String username;
        String password;

        public EmployeeInfo(String name, String username, String password) {
            this.name = name;
            this.username = username;
            this.password = password;
        }
    }

    // BuyerInfo class
    static class BuyerInfo {
        String name;
        String fatherName;
        String cnic;
        String phoneNumber;
        String city;
        String password;

        public BuyerInfo(String name, String fatherName, String cnic, String phoneNumber, String city, String password) {
            this.name = name;
            this.fatherName = fatherName;
            this.cnic = cnic;
            this.phoneNumber = phoneNumber;
            this.city = city;
            this.password = password;
        }
    }

    // Car class
    static class Car {
        String brand;
        String model;
        int year;
        double price;
        int quantity;

        public Car(String brand, String model, int year, double price, int quantity) {
            this.brand = brand;
            this.model = model;
            this.year = year;
            this.price = price;
            this.quantity = quantity;
        }
    }

    // Base class ShowroomManagement
    static abstract class ShowroomManagement {
        protected ArrayList<EmployeeInfo> employees = new ArrayList<>();
        protected ArrayList<BuyerInfo> buyerRecords = new ArrayList<>();
        protected ArrayList<Car> showroom = new ArrayList<>();

        protected static final String ADMIN_USERNAME = "admin";
        protected static final String ADMIN_PASSWORD = "pass";

        public ShowroomManagement() {
            // Initialize employee data
            employees.add(new EmployeeInfo("Muhammad", "employee1", "password1"));
            employees.add(new EmployeeInfo("Ali", "employee2", "password2"));

            // Load data from files
            loadBuyerDataFromFile();
            loadCarDataFromFile();
        }

        protected void loadBuyerDataFromFile() {
            try (BufferedReader reader = new BufferedReader(new FileReader("buyerData.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String name = line;
                    String fatherName = reader.readLine();
                    String cnic = reader.readLine();
                    String phoneNumber = reader.readLine();
                    String city = reader.readLine();
                    String password = reader.readLine();

                    buyerRecords.add(new BuyerInfo(name, fatherName, cnic, phoneNumber, city, password));
                }
            } catch (IOException e) {
                // File doesn't exist yet, that's okay
            }
        }

        protected void loadCarDataFromFile() {
            try (BufferedReader reader = new BufferedReader(new FileReader("carData.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String brand = line;
                    String model = reader.readLine();
                    int year = Integer.parseInt(reader.readLine());
                    double price = Double.parseDouble(reader.readLine());
                    int quantity = Integer.parseInt(reader.readLine());

                    showroom.add(new Car(brand, model, year, price, quantity));
                }
            } catch (IOException e) {
                // File doesn't exist yet, that's okay
            }
        }

        protected void saveBuyerDataToFile() {
            try (PrintWriter writer = new PrintWriter(new FileWriter("buyerData.txt"))) {
                for (BuyerInfo buyer : buyerRecords) {
                    writer.println(buyer.name);
                    writer.println(buyer.fatherName);
                    writer.println(buyer.cnic);
                    writer.println(buyer.phoneNumber);
                    writer.println(buyer.city);
                    writer.println(buyer.password);
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error saving buyer data: " + e.getMessage());
            }
        }

        protected void saveCarDataToFile() {
            try (PrintWriter writer = new PrintWriter(new FileWriter("carData.txt"))) {
                for (Car car : showroom) {
                    writer.println(car.brand);
                    writer.println(car.model);
                    writer.println(car.year);
                    writer.println(car.price);
                    writer.println(car.quantity);
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error saving car data: " + e.getMessage());
            }
        }

        protected void displayShowroom(JTextArea textArea) {
            textArea.setText("=====Showroom Data=====\n");
            if (!showroom.isEmpty()) {
                for (int i = 0; i < showroom.size(); i++) {
                    Car car = showroom.get(i);
                    textArea.append("Car " + (i + 1) + ":\n");
                    textArea.append("Brand: " + car.brand + "\n");
                    textArea.append("Model: " + car.model + "\n");
                    textArea.append("Year: " + car.year + "\n");
                    textArea.append("Price: $" + car.price + "\n");
                    textArea.append("Quantity: " + car.quantity + "\n\n");
                }
            } else {
                textArea.append("Showroom is empty.\n");
            }
        }

        protected void searchCarByPriceRange(JTextArea textArea, double minPrice, double maxPrice) {
            textArea.setText("\n=====Search Results by Price Range=====\n");
            boolean found = false;
            for (Car car : showroom) {
                if (car.price >= minPrice && car.price <= maxPrice) {
                    textArea.append("Brand: " + car.brand + "\n");
                    textArea.append("Model: " + car.model + "\n");
                    textArea.append("Year: " + car.year + "\n");
                    textArea.append("Price: $" + car.price + "\n");
                    textArea.append("Quantity: " + car.quantity + "\n\n");
                    found = true;
                }
            }

            if (!found) {
                textArea.append("No cars found within the specified price range.\n");
            }
        }

        protected void searchCarByYear(JTextArea textArea, int searchYear) {
            textArea.setText("\n=====Search Results by Manufacturing Year=====\n");
            boolean found = false;
            for (Car car : showroom) {
                if (car.year == searchYear) {
                    textArea.append("Brand: " + car.brand + "\n");
                    textArea.append("Model: " + car.model + "\n");
                    textArea.append("Year: " + car.year + "\n");
                    textArea.append("Price: $" + car.price + "\n");
                    textArea.append("Quantity: " + car.quantity + "\n\n");
                    found = true;
                }
            }

            if (!found) {
                textArea.append("No cars found manufactured in the specified year.\n");
            }
        }

        protected void searchCarByBrand(JTextArea textArea, String searchBrand) {
            textArea.setText("\n=====Search Results by Car Brand=====\n");
            boolean found = false;
            for (Car car : showroom) {
                if (car.brand.equalsIgnoreCase(searchBrand)) {
                    textArea.append("Brand: " + car.brand + "\n");
                    textArea.append("Model: " + car.model + "\n");
                    textArea.append("Year: " + car.year + "\n");
                    textArea.append("Price: $" + car.price + "\n");
                    textArea.append("Quantity: " + car.quantity + "\n\n");
                    found = true;
                }
            }

            if (!found) {
                textArea.append("No cars found with the specified brand.\n");
            }
        }

        protected void searchCar(JTextArea textArea, String searchModel) {
            textArea.setText("\n=====Search Car in Showroom=====\n");
            if (!showroom.isEmpty()) {
                boolean found = false;
                for (Car car : showroom) {
                    if (car.model.equalsIgnoreCase(searchModel)) {
                        textArea.append("Car found!\n");
                        textArea.append("Brand: " + car.brand + "\n");
                        textArea.append("Model: " + car.model + "\n");
                        textArea.append("Year: " + car.year + "\n");
                        textArea.append("Price: $" + car.price + "\n");
                        textArea.append("Quantity: " + car.quantity + "\n\n");
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    textArea.append("Car not found in the showroom.\n");
                }
            } else {
                textArea.append("Showroom is empty.\n");
            }
        }

        protected void advancedCarSearch(JFrame parent) {
            JFrame searchFrame = new JFrame("Advanced Car Search");
            searchFrame.setSize(500, 400);
            searchFrame.setLayout(new BorderLayout());

            JPanel searchPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            searchPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            JButton brandSearchBtn = new JButton("Search by Brand");
            JButton priceSearchBtn = new JButton("Search by Price Range");
            JButton yearSearchBtn = new JButton("Search by Year");
            JButton modelSearchBtn = new JButton("Search by Model");
            JButton backBtn = new JButton("Back to Previous Menu");

            JTextArea resultArea = new JTextArea();
            resultArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(resultArea);

            brandSearchBtn.addActionListener(e -> {
                String brand = JOptionPane.showInputDialog(searchFrame, "Enter car brand to search:");
                if (brand != null && !brand.isEmpty()) {
                    searchCarByBrand(resultArea, brand);
                }
            });

            priceSearchBtn.addActionListener(e -> {
                try {
                    String minStr = JOptionPane.showInputDialog(searchFrame, "Enter minimum price:");
                    String maxStr = JOptionPane.showInputDialog(searchFrame, "Enter maximum price:");
                    if (minStr != null && maxStr != null) {
                        double minPrice = Double.parseDouble(minStr);
                        double maxPrice = Double.parseDouble(maxStr);
                        searchCarByPriceRange(resultArea, minPrice, maxPrice);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(searchFrame, "Please enter valid numbers for prices.");
                }
            });

            yearSearchBtn.addActionListener(e -> {
                try {
                    String yearStr = JOptionPane.showInputDialog(searchFrame, "Enter manufacturing year to search:");
                    if (yearStr != null) {
                        int year = Integer.parseInt(yearStr);
                        searchCarByYear(resultArea, year);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(searchFrame, "Please enter a valid year.");
                }
            });

            modelSearchBtn.addActionListener(e -> {
                String model = JOptionPane.showInputDialog(searchFrame, "Enter car model to search:");
                if (model != null && !model.isEmpty()) {
                    searchCar(resultArea, model);
                }
            });

            backBtn.addActionListener(e -> searchFrame.dispose());

            searchPanel.add(brandSearchBtn);
            searchPanel.add(priceSearchBtn);
            searchPanel.add(yearSearchBtn);
            searchPanel.add(modelSearchBtn);
            searchPanel.add(backBtn);

            searchFrame.add(searchPanel, BorderLayout.NORTH);
            searchFrame.add(scrollPane, BorderLayout.CENTER);
            searchFrame.setLocationRelativeTo(parent);
            searchFrame.setVisible(true);
        }

        abstract void mainMenu(JFrame parent);
    }

    // Admin class
    static class Admin extends ShowroomManagement {
        public boolean adminLogin(String username, String password) {
            return username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD);
        }

        @Override
        void mainMenu(JFrame parent) {
            JFrame adminFrame = new JFrame("Admin Menu");
            adminFrame.setSize(800, 600);
            adminFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            adminFrame.setLayout(new BorderLayout());

            JPanel buttonPanel = new JPanel(new GridLayout(8, 1, 10, 10));
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            JButton addCarBtn = new JButton("Add Car");
            JButton displayShowroomBtn = new JButton("Display Showroom");
            JButton searchCarBtn = new JButton("Advanced Car Search");
            JButton updateCarBtn = new JButton("Update Car");
            JButton addEmployeeBtn = new JButton("Add Employee");
            JButton displayEmployeesBtn = new JButton("Display Employees");
            JButton viewBuyersBtn = new JButton("View Buyer Records");
            JButton logoutBtn = new JButton("Logout");

            JTextArea displayArea = new JTextArea();
            displayArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(displayArea);

            addCarBtn.addActionListener(e -> addCar(adminFrame));
            displayShowroomBtn.addActionListener(e -> displayShowroom(displayArea));
            searchCarBtn.addActionListener(e -> advancedCarSearch(adminFrame));
            updateCarBtn.addActionListener(e -> updateCar(adminFrame));
            addEmployeeBtn.addActionListener(e -> addEmployee(adminFrame));
            displayEmployeesBtn.addActionListener(e -> displayEmployees(displayArea));
            viewBuyersBtn.addActionListener(e -> viewBuyerRecords(displayArea));
            logoutBtn.addActionListener(e -> adminFrame.dispose());

            buttonPanel.add(addCarBtn);
            buttonPanel.add(displayShowroomBtn);
            buttonPanel.add(searchCarBtn);
            buttonPanel.add(updateCarBtn);
            buttonPanel.add(addEmployeeBtn);
            buttonPanel.add(displayEmployeesBtn);
            buttonPanel.add(viewBuyersBtn);
            buttonPanel.add(logoutBtn);

            adminFrame.add(buttonPanel, BorderLayout.WEST);
            adminFrame.add(scrollPane, BorderLayout.CENTER);
            adminFrame.setLocationRelativeTo(parent);
            adminFrame.setVisible(true);
        }

        private void addCar(JFrame parent) {
            JFrame addCarFrame = new JFrame("Add Car");
            addCarFrame.setSize(400, 400);
            addCarFrame.setLayout(new GridLayout(6, 2, 10, 10));

            JLabel brandLabel = new JLabel("Brand:");
            JTextField brandField = new JTextField();
            JLabel modelLabel = new JLabel("Model:");
            JTextField modelField = new JTextField();
            JLabel yearLabel = new JLabel("Year:");
            JTextField yearField = new JTextField();
            JLabel priceLabel = new JLabel("Price:");
            JTextField priceField = new JTextField();
            JLabel quantityLabel = new JLabel("Quantity:");
            JTextField quantityField = new JTextField();
            JButton addBtn = new JButton("Add Car");
            JButton cancelBtn = new JButton("Cancel");

            addBtn.addActionListener(e -> {
                try {
                    String brand = brandField.getText();
                    String model = modelField.getText();
                    int year = Integer.parseInt(yearField.getText());
                    double price = Double.parseDouble(priceField.getText());
                    int quantity = Integer.parseInt(quantityField.getText());

                    if (brand.isEmpty() || model.isEmpty()) {
                        JOptionPane.showMessageDialog(addCarFrame, "Brand and model cannot be empty.");
                        return;
                    }

                    showroom.add(new Car(brand, model, year, price, quantity));
                    saveCarDataToFile();
                    JOptionPane.showMessageDialog(addCarFrame, "Car added successfully.");
                    addCarFrame.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addCarFrame, "Please enter valid numbers for year, price, and quantity.");
                }
            });

            cancelBtn.addActionListener(e -> addCarFrame.dispose());

            addCarFrame.add(brandLabel);
            addCarFrame.add(brandField);
            addCarFrame.add(modelLabel);
            addCarFrame.add(modelField);
            addCarFrame.add(yearLabel);
            addCarFrame.add(yearField);
            addCarFrame.add(priceLabel);
            addCarFrame.add(priceField);
            addCarFrame.add(quantityLabel);
            addCarFrame.add(quantityField);
            addCarFrame.add(addBtn);
            addCarFrame.add(cancelBtn);

            addCarFrame.setLocationRelativeTo(parent);
            addCarFrame.setVisible(true);
        }

        private void updateCar(JFrame parent) {
            JFrame updateFrame = new JFrame("Update Car");
            updateFrame.setSize(400, 400);
            updateFrame.setLayout(new BorderLayout());

            JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
            JLabel modelLabel = new JLabel("Enter model to update:");
            JTextField modelField = new JTextField();
            JButton searchBtn = new JButton("Search");
            JTextArea resultArea = new JTextArea();
            resultArea.setEditable(false);

            searchBtn.addActionListener(e -> {
                String model = modelField.getText();
                if (model.isEmpty()) {
                    JOptionPane.showMessageDialog(updateFrame, "Please enter a model to search.");
                    return;
                }

                boolean found = false;
                for (Car car : showroom) {
                    if (car.model.equalsIgnoreCase(model)) {
                        showUpdateCarForm(updateFrame, car);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(updateFrame, "Car not found in the showroom.");
                }
            });

            inputPanel.add(modelLabel);
            inputPanel.add(modelField);
            inputPanel.add(searchBtn);

            updateFrame.add(inputPanel, BorderLayout.NORTH);
            updateFrame.add(new JScrollPane(resultArea), BorderLayout.CENTER);
            updateFrame.setLocationRelativeTo(parent);
            updateFrame.setVisible(true);
        }

        private void showUpdateCarForm(JFrame parent, Car car) {
            JFrame updateForm = new JFrame("Update Car Details");
            updateForm.setSize(400, 400);
            updateForm.setLayout(new GridLayout(6, 2, 10, 10));

            JLabel brandLabel = new JLabel("Brand:");
            JTextField brandField = new JTextField(car.brand);
            JLabel modelLabel = new JLabel("Model:");
            JTextField modelField = new JTextField(car.model);
            JLabel yearLabel = new JLabel("Year:");
            JTextField yearField = new JTextField(String.valueOf(car.year));
            JLabel priceLabel = new JLabel("Price:");
            JTextField priceField = new JTextField(String.valueOf(car.price));
            JLabel quantityLabel = new JLabel("Quantity:");
            JTextField quantityField = new JTextField(String.valueOf(car.quantity));
            JButton updateBtn = new JButton("Update");
            JButton cancelBtn = new JButton("Cancel");

            updateBtn.addActionListener(e -> {
                try {
                    car.brand = brandField.getText();
                    car.model = modelField.getText();
                    car.year = Integer.parseInt(yearField.getText());
                    car.price = Double.parseDouble(priceField.getText());
                    car.quantity = Integer.parseInt(quantityField.getText());

                    if (car.brand.isEmpty() || car.model.isEmpty()) {
                        JOptionPane.showMessageDialog(updateForm, "Brand and model cannot be empty.");
                        return;
                    }

                    saveCarDataToFile();
                    JOptionPane.showMessageDialog(updateForm, "Car details updated successfully!");
                    updateForm.dispose();
                    parent.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(updateForm, "Please enter valid numbers for year, price, and quantity.");
                }
            });

            cancelBtn.addActionListener(e -> updateForm.dispose());

            updateForm.add(brandLabel);
            updateForm.add(brandField);
            updateForm.add(modelLabel);
            updateForm.add(modelField);
            updateForm.add(yearLabel);
            updateForm.add(yearField);
            updateForm.add(priceLabel);
            updateForm.add(priceField);
            updateForm.add(quantityLabel);
            updateForm.add(quantityField);
            updateForm.add(updateBtn);
            updateForm.add(cancelBtn);

            updateForm.setLocationRelativeTo(parent);
            updateForm.setVisible(true);
        }

        private void addEmployee(JFrame parent) {
            JFrame addEmpFrame = new JFrame("Add Employee");
            addEmpFrame.setSize(400, 300);
            addEmpFrame.setLayout(new GridLayout(4, 2, 10, 10));

            JLabel nameLabel = new JLabel("Name:");
            JTextField nameField = new JTextField();
            JLabel userLabel = new JLabel("Username:");
            JTextField userField = new JTextField();
            JLabel passLabel = new JLabel("Password:");
            JTextField passField = new JTextField();
            JButton addBtn = new JButton("Add");
            JButton cancelBtn = new JButton("Cancel");

            addBtn.addActionListener(e -> {
                String name = nameField.getText();
                String username = userField.getText();
                String password = passField.getText();

                if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(addEmpFrame, "All fields are required.");
                    return;
                }

                employees.add(new EmployeeInfo(name, username, password));
                JOptionPane.showMessageDialog(addEmpFrame, "Employee added successfully.");
                addEmpFrame.dispose();
            });

            cancelBtn.addActionListener(e -> addEmpFrame.dispose());

            addEmpFrame.add(nameLabel);
            addEmpFrame.add(nameField);
            addEmpFrame.add(userLabel);
            addEmpFrame.add(userField);
            addEmpFrame.add(passLabel);
            addEmpFrame.add(passField);
            addEmpFrame.add(addBtn);
            addEmpFrame.add(cancelBtn);

            addEmpFrame.setLocationRelativeTo(parent);
            addEmpFrame.setVisible(true);
        }

        private void displayEmployees(JTextArea textArea) {
            textArea.setText("=====Employee Data=====\n");
            if (!employees.isEmpty()) {
                for (int i = 0; i < employees.size(); i++) {
                    EmployeeInfo emp = employees.get(i);
                    textArea.append("Employee " + (i + 1) + ":\n");
                    textArea.append("Name: " + emp.name + "\n");
                    textArea.append("Username: " + emp.username + "\n");
                    textArea.append("Password: " + emp.password + "\n\n");
                }
            } else {
                textArea.append("No employees to display.\n");
            }
        }

        private void viewBuyerRecords(JTextArea textArea) {
            textArea.setText("\n=====Buyer Records=====\n");
            if (!buyerRecords.isEmpty()) {
                for (int i = 0; i < buyerRecords.size(); i++) {
                    BuyerInfo buyer = buyerRecords.get(i);
                    textArea.append("Buyer " + (i + 1) + ":\n");
                    textArea.append("Name: " + buyer.name + "\n");
                    textArea.append("Father's Name: " + buyer.fatherName + "\n");
                    textArea.append("CNIC: " + buyer.cnic + "\n");
                    textArea.append("Phone Number: " + buyer.phoneNumber + "\n");
                    textArea.append("City: " + buyer.city + "\n");
                    textArea.append("Password: " + buyer.password + "\n\n");
                }
            } else {
                textArea.append("No buyer records to display.\n");
            }
        }
    }

    // Buyer class
    static class Buyer extends ShowroomManagement {
        private BuyerInfo currentBuyer;

        public boolean buyerLogin(String cnic, String password) {
            for (BuyerInfo buyer : buyerRecords) {
                if (buyer.cnic.equals(cnic) && buyer.password.equals(password)) {
                    currentBuyer = buyer;
                    JOptionPane.showMessageDialog(null, "Buyer login successful. Welcome, " + buyer.name + "!");
                    return true;
                }
            }
            JOptionPane.showMessageDialog(null, "Invalid CNIC or password.");
            return false;
        }

        @Override
        void mainMenu(JFrame parent) {
            JFrame buyerFrame = new JFrame("Buyer Menu - Welcome " + currentBuyer.name);
            buyerFrame.setSize(800, 600);
            buyerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            buyerFrame.setLayout(new BorderLayout());

            JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            JButton buyCarBtn = new JButton("Buy Car");
            JButton searchCarBtn = new JButton("Advanced Car Search");
            JButton logoutBtn = new JButton("Logout");

            JTextArea displayArea = new JTextArea();
            displayArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(displayArea);

            buyCarBtn.addActionListener(e -> buyCar(buyerFrame));
            searchCarBtn.addActionListener(e -> advancedCarSearch(buyerFrame));
            logoutBtn.addActionListener(e -> buyerFrame.dispose());

            buttonPanel.add(buyCarBtn);
            buttonPanel.add(searchCarBtn);
            buttonPanel.add(logoutBtn);

            buyerFrame.add(buttonPanel, BorderLayout.WEST);
            buyerFrame.add(scrollPane, BorderLayout.CENTER);
            buyerFrame.setLocationRelativeTo(parent);
            buyerFrame.setVisible(true);
        }

        public void buyerSignup(JFrame parent) {
            JFrame signupFrame = new JFrame("Buyer Signup");
            signupFrame.setSize(500, 500);
            signupFrame.setLayout(new GridLayout(13, 2, 10, 10));

            // Name
            JLabel nameLabel = new JLabel("Name:");
            JTextField nameField = new JTextField();
            JLabel nameNote = new JLabel("(First letter uppercase, rest lowercase)");
            nameNote.setForeground(Color.GRAY);

            // Father's Name
            JLabel fatherLabel = new JLabel("Father's Name:");
            JTextField fatherField = new JTextField();
            JLabel fatherNote = new JLabel("(First letter uppercase, rest lowercase)");
            fatherNote.setForeground(Color.GRAY);

            // CNIC
            JLabel cnicLabel = new JLabel("CNIC (13 digits):");
            JTextField cnicField = new JTextField();
            JLabel cnicNote = new JLabel("(Exactly 13 digits)");
            cnicNote.setForeground(Color.GRAY);

            // Phone Number
            JLabel phoneLabel = new JLabel("Phone Number:");
            JTextField phoneField = new JTextField();
            JLabel phoneNote = new JLabel("(Must start with 0, 11 digits)");
            phoneNote.setForeground(Color.GRAY);

            // City
            JLabel cityLabel = new JLabel("City:");
            JTextField cityField = new JTextField();
            JLabel cityNote = new JLabel("(First letter uppercase, rest lowercase)");
            cityNote.setForeground(Color.GRAY);

            // Password
            JLabel passLabel = new JLabel("Password:");
            JPasswordField passField = new JPasswordField();
            JLabel passNote = new JLabel("(8 chars, 1 uppercase, 1 special char)");
            passNote.setForeground(Color.GRAY);

            JButton signupBtn = new JButton("Sign Up");
            JButton cancelBtn = new JButton("Cancel");

            signupBtn.addActionListener(e -> {
                String name = nameField.getText();
                String fatherName = fatherField.getText();
                String cnic = cnicField.getText();
                String phone = phoneField.getText();
                String city = cityField.getText();
                String password = new String(passField.getPassword());

                // Validate name
                if (name.isEmpty() || !name.matches("[A-Z][a-z]+")) {
                    JOptionPane.showMessageDialog(signupFrame, "Invalid name. Must start with uppercase, rest lowercase.");
                    return;
                }

                // Validate father's name
                if (fatherName.isEmpty() || !fatherName.matches("[A-Z][a-z]+")) {
                    JOptionPane.showMessageDialog(signupFrame, "Invalid father's name. Must start with uppercase, rest lowercase.");
                    return;
                }

                // Validate CNIC
                if (cnic.isEmpty() || !cnic.matches("\\d{13}")) {
                    JOptionPane.showMessageDialog(signupFrame, "Invalid CNIC. Must be exactly 13 digits.");
                    return;
                }

                // Validate phone
                if (phone.isEmpty() || !phone.matches("0\\d{10}")) {
                    JOptionPane.showMessageDialog(signupFrame, "Invalid phone number. Must start with 0 and be 11 digits.");
                    return;
                }

                // Validate city
                if (city.isEmpty() || !city.matches("[A-Z][a-z]+")) {
                    JOptionPane.showMessageDialog(signupFrame, "Invalid city. Must start with uppercase, rest lowercase.");
                    return;
                }

                // Validate password
                if (password.isEmpty() || password.length() != 8 || !password.matches(".*[A-Z].*") || !password.matches(".*[^a-zA-Z0-9].*")) {
                    JOptionPane.showMessageDialog(signupFrame, "Invalid password. Must be 8 characters with at least one uppercase and one special character.");
                    return;
                }

                // Check if CNIC already exists
                for (BuyerInfo buyer : buyerRecords) {
                    if (buyer.cnic.equals(cnic)) {
                        JOptionPane.showMessageDialog(signupFrame, "CNIC already registered.");
                        return;
                    }
                }

                buyerRecords.add(new BuyerInfo(name, fatherName, cnic, phone, city, password));
                saveBuyerDataToFile();
                JOptionPane.showMessageDialog(signupFrame, "Signup successful! You can now login using your CNIC and password.");
                signupFrame.dispose();
            });

            cancelBtn.addActionListener(e -> signupFrame.dispose());

            signupFrame.add(nameLabel);
            signupFrame.add(nameField);
            signupFrame.add(nameNote);
            signupFrame.add(new JLabel()); // empty for layout
            signupFrame.add(fatherLabel);
            signupFrame.add(fatherField);
            signupFrame.add(fatherNote);
            signupFrame.add(new JLabel());
            signupFrame.add(cnicLabel);
            signupFrame.add(cnicField);
            signupFrame.add(cnicNote);
            signupFrame.add(new JLabel());
            signupFrame.add(phoneLabel);
            signupFrame.add(phoneField);
            signupFrame.add(phoneNote);
            signupFrame.add(new JLabel());
            signupFrame.add(cityLabel);
            signupFrame.add(cityField);
            signupFrame.add(cityNote);
            signupFrame.add(new JLabel());
            signupFrame.add(passLabel);
            signupFrame.add(passField);
            signupFrame.add(passNote);
            signupFrame.add(new JLabel());
            signupFrame.add(signupBtn);
            signupFrame.add(cancelBtn);

            signupFrame.setLocationRelativeTo(parent);
            signupFrame.setVisible(true);
        }

        private void buyCar(JFrame parent) {
            if (showroom.isEmpty()) {
                JOptionPane.showMessageDialog(parent, "No cars available in the showroom.");
                return;
            }

            JFrame buyFrame = new JFrame("Buy Car");
            buyFrame.setSize(600, 500);
            buyFrame.setLayout(new BorderLayout());

            JTextArea carListArea = new JTextArea();
            carListArea.setEditable(false);
            displayShowroom(carListArea);
            JScrollPane scrollPane = new JScrollPane(carListArea);

            JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            JLabel brandLabel = new JLabel("Enter car brand:");
            JTextField brandField = new JTextField();
            JLabel modelLabel = new JLabel("Enter car model:");
            JTextField modelField = new JTextField();
            JLabel quantityLabel = new JLabel("Enter quantity:");
            JTextField quantityField = new JTextField();
            JButton buyBtn = new JButton("Purchase");
            JButton cancelBtn = new JButton("Cancel");

            buyBtn.addActionListener(e -> {
                String brand = brandField.getText();
                String model = modelField.getText();
                String quantityStr = quantityField.getText();

                if (brand.isEmpty() || model.isEmpty() || quantityStr.isEmpty()) {
                    JOptionPane.showMessageDialog(buyFrame, "Please fill in all fields.");
                    return;
                }

                try {
                    int quantity = Integer.parseInt(quantityStr);
                    if (quantity <= 0) {
                        JOptionPane.showMessageDialog(buyFrame, "Quantity must be a positive number.");
                        return;
                    }

                    for (Car car : showroom) {
                        if (car.brand.equalsIgnoreCase(brand) && car.model.equalsIgnoreCase(model)) {
                            if (quantity > car.quantity) {
                                JOptionPane.showMessageDialog(buyFrame, "Not enough quantity available. Only " + car.quantity + " left.");
                                return;
                            }

                            car.quantity -= quantity;
                            saveCarDataToFile();

                            // Show invoice
                            showInvoice(car, quantity);
                            buyFrame.dispose();
                            return;
                        }
                    }

                    JOptionPane.showMessageDialog(buyFrame, "Car not found in the showroom.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(buyFrame, "Please enter a valid number for quantity.");
                }
            });

            cancelBtn.addActionListener(e -> buyFrame.dispose());

            inputPanel.add(brandLabel);
            inputPanel.add(brandField);
            inputPanel.add(modelLabel);
            inputPanel.add(modelField);
            inputPanel.add(quantityLabel);
            inputPanel.add(quantityField);

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(buyBtn);
            buttonPanel.add(cancelBtn);

            buyFrame.add(scrollPane, BorderLayout.CENTER);
            buyFrame.add(inputPanel, BorderLayout.NORTH);
            buyFrame.add(buttonPanel, BorderLayout.SOUTH);
            buyFrame.setLocationRelativeTo(parent);
            buyFrame.setVisible(true);
        }

        private void showInvoice(Car car, int quantity) {
            JFrame invoiceFrame = new JFrame("Purchase Invoice");
            invoiceFrame.setSize(500, 400);
            invoiceFrame.setLayout(new BorderLayout());

            JTextArea invoiceArea = new JTextArea();
            invoiceArea.setEditable(false);
            invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

            invoiceArea.append("                            You have successfully purchased " + quantity + " car(s)!\n");
            invoiceArea.append("                                   =====Car Invoice=====\n");
            invoiceArea.append("    ///////////////////////////////////////////////////////////\n");
            invoiceArea.append(String.format("                    |Brand :------------------|%s|\n", car.brand));
            invoiceArea.append(String.format("                    |Model :------------------|%s|\n", car.model));
            invoiceArea.append(String.format("                    |Year  :------------------|%d|\n", car.year));
            invoiceArea.append(String.format("                    |Price :------------------|%.2f|\n", car.price));
            invoiceArea.append(String.format("                    |Quantity:----------------|%d|\n", quantity));
            invoiceArea.append(String.format("                    |Total Amount:------------|%.2f|\n", car.price * quantity));
            invoiceArea.append("     ________________________________________________________\n");
            invoiceArea.append("     # This is a computer generated invoice and it does not\n");
            invoiceArea.append("     require an authorised signature #\n");
            invoiceArea.append(" \n");
            invoiceArea.append("    ///////////////////////////////////////////////////////////\n");
            invoiceArea.append("    You are advised to pay up the amount before due date.\n");
            invoiceArea.append("    Otherwise penalty fee will be applied\n");
            invoiceArea.append("    ///////////////////////////////////////////////////////////\n");

            JButton okBtn = new JButton("OK");
            okBtn.addActionListener(e -> {
                invoiceFrame.dispose();
                if (wantToShopAgain()) {
                    // Return to buyer menu
                } else {
                    System.exit(0);
                }
            });

            invoiceFrame.add(new JScrollPane(invoiceArea), BorderLayout.CENTER);
            invoiceFrame.add(okBtn, BorderLayout.SOUTH);
            invoiceFrame.setLocationRelativeTo(null);
            invoiceFrame.setVisible(true);
        }

        private boolean wantToShopAgain() {
            int option = JOptionPane.showConfirmDialog(null, "Do you want to shop for another car?", "Continue Shopping", JOptionPane.YES_NO_OPTION);
            return option == JOptionPane.YES_OPTION;
        }
    }
}

