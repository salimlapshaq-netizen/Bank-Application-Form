package firstbankuganda.bankaccountform;

import java.time.LocalDate;
import java.time.Period;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BankAccountForm extends Application {

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#F8FAFC;");

        // ================= HEADER =================

        HBox header = new HBox(15);
        header.setPadding(new Insets(20));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color:#0F2D6B;");

        Circle logo = new Circle(20);
        logo.setFill(Color.web("#FBBF24"));

        Label bankName = new Label("FIRST BANK UGANDA");
        bankName.setTextFill(Color.WHITE);
        bankName.setFont(Font.font("Arial", FontWeight.BOLD, 28));

        header.getChildren().addAll(logo, bankName);
        root.setTop(header);

        // ================= FORM GRID =================

        GridPane formGrid = new GridPane();
        formGrid.setHgap(25);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(25));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);

        formGrid.getColumnConstraints().addAll(col1, col2);

        // ================= PERSONAL DETAILS =================

        VBox personalBox = new VBox(15);

        Label personalTitle = new Label("Personal Details");
        personalTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        TextField txtFirstName = new TextField();
        txtFirstName.setPromptText("First Name");

        TextField txtLastName = new TextField();
        txtLastName.setPromptText("Last Name");

        TextField txtNIN = new TextField();
        txtNIN.setPromptText("National ID (NIN)");

        TextField txtSecondNIN = new TextField();
        txtSecondNIN.setPromptText("Second NIN (Joint Accounts Only)");

        ComboBox<Integer> cmbYear = new ComboBox<>();

        for (int y = 1950; y <= 2026; y++) {
            cmbYear.getItems().add(y);
        }

        ComboBox<String> cmbMonth = new ComboBox<>();

        cmbMonth.getItems().addAll(
                "January",
                "February",
                "March",
                "April",
                "May",
                "June",
                "July",
                "August",
                "September",
                "October",
                "November",
                "December"
        );

        ComboBox<Integer> cmbDay = new ComboBox<>();

        HBox dobBox = new HBox(10, cmbYear, cmbMonth, cmbDay);

        Label lblAge = new Label("Age:");

        // ================= LEAP YEAR + AGE =================

        Runnable updateDays = () -> {

            if (cmbYear.getValue() == null || cmbMonth.getValue() == null) {
                return;
            }

            int year = cmbYear.getValue();
            int daysInMonth;

            switch (cmbMonth.getValue()) {

                case "April":
                case "June":
                case "September":
                case "November":
                    daysInMonth = 30;
                    break;

                case "February":

                    if (java.time.Year.isLeap(year)) {
                        daysInMonth = 29;
                    } else {
                        daysInMonth = 28;
                    }

                    break;

                default:
                    daysInMonth = 31;
            }

            cmbDay.getItems().clear();

            for (int d = 1; d <= daysInMonth; d++) {
                cmbDay.getItems().add(d);
            }
        };

        cmbYear.setOnAction(e -> updateDays.run());
        cmbMonth.setOnAction(e -> updateDays.run());

        Runnable updateAge = () -> {

            if (cmbYear.getValue() == null ||
                    cmbMonth.getValue() == null ||
                    cmbDay.getValue() == null) {
                return;
            }

            int year = cmbYear.getValue();

            int month = cmbMonth.getSelectionModel()
                    .getSelectedIndex() + 1;

            int day = cmbDay.getValue();

            LocalDate dob =
                    LocalDate.of(year, month, day);

            int age =
                    Period.between(
                            dob,
                            LocalDate.now()
                    ).getYears();

            lblAge.setText("Age: " + age);
        };

        cmbYear.setOnAction(e -> {
            updateDays.run();
            updateAge.run();
        });

        cmbMonth.setOnAction(e -> {
            updateDays.run();
            updateAge.run();
        });

        cmbDay.setOnAction(e -> updateAge.run());

        personalBox.getChildren().addAll(
                personalTitle,

                new Label("First Name"),
                txtFirstName,

                new Label("Last Name"),
                txtLastName,

                new Label("National ID"),
                txtNIN,

                new Label("Second NIN"),
                txtSecondNIN,

                new Label("Date of Birth"),
                dobBox,

                lblAge
        );

        // ================= ACCOUNT DETAILS =================

        VBox accountBox = new VBox(15);

        Label accountTitle = new Label("Account & Contact");
        accountTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Email");

        TextField txtConfirmEmail = new TextField();
        txtConfirmEmail.setPromptText("Confirm Email");

        TextField txtPhone = new TextField();
        txtPhone.setPromptText("Phone Number");

        ComboBox<String> cmbAccountType = new ComboBox<>();

        cmbAccountType.getItems().addAll(
                "Savings",
                "Current",
                "Fixed Deposit",
                "Student",
                "Joint"
        );

        ComboBox<String> cmbBranch = new ComboBox<>();

        cmbBranch.getItems().addAll(
                "Kampala",
                "Gulu",
                "Mbarara",
                "Jinja",
                "Mbale"
        );

        PasswordField txtPin = new PasswordField();
        txtPin.setPromptText("PIN");

        PasswordField txtConfirmPin = new PasswordField();
        txtConfirmPin.setPromptText("Confirm PIN");

        TextField txtDeposit = new TextField();
        txtDeposit.setPromptText("Opening Deposit");

        Label depositInfo =
        new Label("Select Account Type");

        depositInfo.setStyle("-fx-text-fill:#16A34A;");
        cmbAccountType.setOnAction(e -> {

    String accountType = cmbAccountType.getValue();

    if (accountType == null) {
        depositInfo.setText("Select Account Type");
        return;
    }

    switch (accountType) {
        case "Savings":
    depositInfo.setText("Minimum Deposit: UGX 50,000");
    break;

        case "Current":
    depositInfo.setText("Minimum Deposit: UGX 200,000");
    break;

        case "Fixed Deposit":
    depositInfo.setText("Minimum Deposit: UGX 1,000,000");
    break;

        case "Student":
    depositInfo.setText("Minimum Deposit: UGX 10,000");
    break;

        case "Joint":
    depositInfo.setText("Minimum Deposit: UGX 100,000");
    break;
    }
});

        accountBox.getChildren().addAll(
                accountTitle,

                new Label("Email"),
                txtEmail,

                new Label("Confirm Email"),
                txtConfirmEmail,

                new Label("Phone Number"),
                txtPhone,

                new Label("Account Type"),
                cmbAccountType,

                new Label("Branch"),
                cmbBranch,

                new Label("PIN"),
                txtPin,

                new Label("Confirm PIN"),
                txtConfirmPin,

                new Label("Opening Deposit"),
                txtDeposit,

                depositInfo
        );

        formGrid.add(personalBox, 0, 0);
        formGrid.add(accountBox, 1, 0);

        // ================= SUMMARY =================

        Label summaryTitle =
                new Label("Account Summary is Below:");

        summaryTitle.setFont(
                Font.font("Arial",
                        FontWeight.BOLD,
                        18));

        TextArea txtSummary = new TextArea();
        txtSummary.setEditable(false);
        txtSummary.setPrefHeight(150);

        Button btnSubmit =
                new Button("Submit Application");
      

        btnSubmit.setStyle(
                "-fx-background-color:#0F2D6B;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;"
        );

        Button btnReset =
                new Button("Reset Form");

        btnReset.setStyle(
                "-fx-background-color:#FBBF24;" +
                        "-fx-font-weight:bold;"
        );

        btnSubmit.setOnAction(e -> {
            
            
        
    // ===== REQUIRED FIELDS =====
Account account = null;
    if (txtFirstName.getText().isEmpty()
            || txtLastName.getText().isEmpty()
            || txtNIN.getText().isEmpty()
            || txtEmail.getText().isEmpty()
            || txtPhone.getText().isEmpty()
            || cmbAccountType.getValue() == null
            || cmbBranch.getValue() == null
            || txtDeposit.getText().isEmpty()) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Missing Information");
        alert.setHeaderText(null);
        alert.setContentText("Please fill in all required fields.");
        alert.showAndWait();
        return;
    }
    
    if (!txtNIN.getText().matches("[A-Z0-9]{14}")) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("NIN Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "NIN must contain exactly 14 letters and numbers."
    );
    alert.showAndWait();
    return;
}
    //===PHONE VALIDATION==
    if (!txtPhone.getText().matches("\\+256[0-9]{9}")) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Phone Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Phone number must be in the format +256771234567"
    );
    alert.showAndWait();
    return;
}
    

    // ===== EMAIL VALIDATION =====

    if (!txtEmail.getText().equals(txtConfirmEmail.getText())) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Email Error");
        alert.setHeaderText(null);
        alert.setContentText("Emails do not match.");
        alert.showAndWait();
        return;
    }
    if (!txtEmail.getText().matches(".+@.+\\..+")) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Email Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Enter a valid email address."
    );
    alert.showAndWait();
    return;
}

    // ===== PIN VALIDATION =====

    if (!txtPin.getText().equals(txtConfirmPin.getText())) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("PIN Error");
        alert.setHeaderText(null);
        alert.setContentText("PINs do not match.");
        alert.showAndWait();
        return;
    }
    if (!txtPin.getText().matches("[0-9]{4,6}")) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("PIN Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "PIN must contain 4 to 6 digits."
    );
    alert.showAndWait();
    return;
}
    if (txtPin.getText().matches("(.)\\1+")) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("PIN Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "PIN cannot contain identical digits only."
    );
    alert.showAndWait();
    return;
}
    
    //===AGE VALIDATION===
    String ageText =
        lblAge.getText().replace("Age: ", "");

if (ageText.isEmpty()) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Age Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Please select Date of Birth."
    );
    alert.showAndWait();
    return;
}

int age = Integer.parseInt(ageText);

if (age < 18 || age > 75) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Age Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Age must be between 18 and 75 years."
    );
    alert.showAndWait();
    return;
}
if ("Student".equals(cmbAccountType.getValue())
        && (age < 18 || age > 25)) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Student Account Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Student Account is only for ages 18 to 25."
    );
    alert.showAndWait();
    return;
}
    
    // ===== DEPOSIT VALIDATION =====

double deposit;

try {

    deposit = Double.parseDouble(
            txtDeposit.getText()
    );

} catch (NumberFormatException ex) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Deposit Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Deposit must be a number."
    );
    alert.showAndWait();
    return;
}

switch (cmbAccountType.getValue()) {

    case "Savings":
        account = new Savings(
                cmbBranch.getValue(),
                deposit
        );
        break;

    case "Current":
        account = new Current(
                cmbBranch.getValue(),
                deposit
        );
        break;

    case "Fixed Deposit":
        account = new Fixed(
                cmbBranch.getValue(),
                deposit
        );
        break;

    case "Student":
        account = new Student(
                cmbBranch.getValue(),
                deposit
        );
        break;

    case "Joint":
        account = new Joint(
                cmbBranch.getValue(),
                deposit
        );
        break;
}

double minimumDeposit =
        account.getMinimumDeposit();

if (deposit < minimumDeposit) {

    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Deposit Error");
    alert.setHeaderText(null);
    alert.setContentText(
            "Minimum deposit for "
            + cmbAccountType.getValue()
            + " Account is UGX "
            + String.format("%,.0f", minimumDeposit)
    );
    alert.showAndWait();
    return;
}

    // === JOINT ACCOUNT VALIDATION ===
    if ("Joint".equals(cmbAccountType.getValue())) {

    if (!txtSecondNIN.getText().matches("[A-Z0-9]{14}")) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Joint Account Error");
        alert.setHeaderText(null);
        alert.setContentText(
                "Second NIN must contain exactly 14 uppercase letters and numbers."
        );
        alert.showAndWait();
        return;
    }
}

    // ===== SUMMARY =====
    
    
    String accountNumber =
        generateAccountNumber(
                cmbBranch.getValue()
        );

    String summary =
            "FIRST BANK UGANDA ACCOUNT APPLICATION\n\n" +

            "Account Number: " + accountNumber + "\n" +
            "First Name: " + txtFirstName.getText() + "\n" +
            "Last Name: " + txtLastName.getText() + "\n" +
            "NIN: " + txtNIN.getText() + "\n" +
            "Second NIN: " + txtSecondNIN.getText() + "\n" +
            "Age: " + lblAge.getText() + "\n\n" +

            "Email: " + txtEmail.getText() + "\n" +
            "Phone: " + txtPhone.getText() + "\n" +
            "Account Type: " + cmbAccountType.getValue() + "\n" +
            "Branch: " + cmbBranch.getValue() + "\n" +
            "Opening Deposit: UGX " + deposit;
    
    

    txtSummary.setText(summary);
   

accountNumber = generateAccountNumber(cmbBranch.getValue());

Database.saveAccount(
    accountNumber,
    txtFirstName.getText(),
    txtLastName.getText(),
    txtNIN.getText(),
    txtEmail.getText(),
    txtPhone.getText(),
    cmbAccountType.getValue(),
    cmbBranch.getValue(),
    deposit
);

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Success");
    alert.setHeaderText(null);
    alert.setContentText(
            "Application submitted successfully."
    );
    
    alert.showAndWait();
});

        btnReset.setOnAction(e -> {

            txtFirstName.clear();
            txtLastName.clear();
            txtNIN.clear();
            txtSecondNIN.clear();

            txtEmail.clear();
            txtConfirmEmail.clear();
            txtPhone.clear();

            txtPin.clear();
            txtConfirmPin.clear();

            txtDeposit.clear();

            cmbYear.setValue(null);
            cmbMonth.setValue(null);
            cmbDay.setValue(null);

            cmbAccountType.getSelectionModel().clearSelection();
            cmbBranch.getSelectionModel().clearSelection();

depositInfo.setText("Select Account Type");

            lblAge.setText("Age:");
            txtSummary.clear();
        });

        HBox buttonBox =
                new HBox(15, btnSubmit, btnReset);

        buttonBox.setAlignment(Pos.CENTER);

        VBox bottomBox =
                new VBox(
                        15,
                        summaryTitle,
                        txtSummary,
                        buttonBox
                );

        bottomBox.setPadding(new Insets(20));

        VBox centerBox =
                new VBox(20, formGrid);

        ScrollPane scrollPane =
                new ScrollPane(centerBox);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        root.setCenter(scrollPane);
        root.setBottom(bottomBox);

        Scene scene =
                new Scene(root, 1100, 1000);

        stage.setTitle("FIRST BANK UGANDA");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
    
    
    
    private static int accountCounter = 1;

private String generateAccountNumber(String branch) {

    String code = "";

    switch (branch) {

        case "Kampala":
            code = "KLA";
            break;

        case "Gulu":
            code = "GUL";
            break;

        case "Mbarara":
            code = "MBA";
            break;

        case "Jinja":
            code = "JIN";
            break;

        case "Mbale":
            code = "MBL";
            break;
    }

    int year = LocalDate.now().getYear();

    return code + "-"
            + year + "-"
            + String.format("%06d", accountCounter++);
}

    public static void main(String[] args) {
        launch(args);
    }
}