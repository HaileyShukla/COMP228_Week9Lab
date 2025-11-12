/*
 * Employment form specifications
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;

public class EmploymentForm extends GridPane {

    private final ApplicantDao applicantDao = new ApplicantDao();

    public EmploymentForm() {
        setHgap(10);
        setVgap(10);
        setPadding(new Insets(20));
        setStyle("-fx-border-color: red; -fx-border-width: 1;");

        Label titleLabel = new Label("Employment Application Form Example");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        add(titleLabel, 0, 0, 2, 1);

        //text fields
        TextField firstNameTextField = new TextField();
        TextField lastNameTextField = new TextField();
        TextField emailTextField = new TextField();
        TextField siteTextField = new TextField("http://");
        TextField positionTextField = new TextField();
        TextField salaryTextField = new TextField();
        DatePicker startDatePicker = new DatePicker();
        TextField phoneTextField = new TextField();
        TextField faxTextField = new TextField();
        TextField companyTextField = new TextField();
        TextArea commentsTextArea = new TextArea();

        //radio buttons
        ToggleGroup relocateGroup = new ToggleGroup();
        RadioButton yesButton = new RadioButton("Yes");
        RadioButton noButton = new RadioButton("No");
        RadioButton unsureButton = new RadioButton("Not sure");
        yesButton.setToggleGroup(relocateGroup);
        noButton.setToggleGroup(relocateGroup);
        unsureButton.setToggleGroup(relocateGroup);
        yesButton.setSelected(true);

        //add all controls
        add(new Label("First Name:"), 0, 1);       
        add(firstNameTextField, 1, 1);
        
        add(new Label("Last Name:"), 0, 2);        
        add(lastNameTextField, 1, 2);
        
        add(new Label("Email:"), 0, 3);            
        add(emailTextField, 1, 3);
        
        add(new Label("Portfolio website:"), 0, 4);
        add(siteTextField, 1, 4);
        
        add(new Label("Position you are applying for:"), 0, 5); 
        add(positionTextField, 1, 5);
        
        add(new Label("Salary requirements:"), 0, 6); 
        add(salaryTextField, 1, 6);
        
        add(new Label("When can you start?"), 0, 7); 
        add(startDatePicker, 1, 7);
        
        add(new Label("Phone:"), 0, 8); 
        add(phoneTextField, 1, 8);
        
        add(new Label("Fax:"), 0, 9); 
        add(faxTextField, 1, 9);
        
        add(new Label("Are you willing to relocate:"), 0, 10);

        HBox relocateBox = new HBox(10, yesButton, noButton, unsureButton);
        relocateBox.setAlignment(Pos.CENTER_LEFT);
        add(relocateBox, 1, 10);

        add(new Label("Last company you worked for:"), 0, 11); 
        add(companyTextField, 1, 11);

        add(new Label("Reference / Comments / Questions:"), 0, 12);
        commentsTextArea.setPrefRowCount(5);
        add(commentsTextArea, 1, 12);

        Button submitButton = new Button("Submit");
        Button readButton = new Button("Read");
        HBox buttonBox = new HBox(10, submitButton, readButton);
        buttonBox.setAlignment(Pos.CENTER);
        add(buttonBox, 1, 13);

        TextArea resultsArea = new TextArea();
        resultsArea.setEditable(false);
        resultsArea.setPrefRowCount(8);
        add(resultsArea, 0, 14, 2, 1);

        //submit button
        submitButton.setOnAction(e -> {

            Applicant a = new Applicant();
            a.setFirstName(firstNameTextField.getText().trim());
            a.setLastName(lastNameTextField.getText().trim());
            a.setEmail(emailTextField.getText().trim());
            a.setWebsite(siteTextField.getText().trim());
            a.setPositionApplied(positionTextField.getText().trim());
            a.setSalaryReq(salaryTextField.getText().trim());
            a.setStartDate(startDatePicker.getValue() != null ?
                    startDatePicker.getValue().toString() : null);
            a.setPhone(phoneTextField.getText().trim());
            a.setFax(faxTextField.getText().trim());
            a.setRelocate(yesButton.isSelected() ? "Yes" :
                           noButton.isSelected() ? "No" : "Not sure");
            a.setLastCompany(companyTextField.getText().trim());
            a.setComments(commentsTextArea.getText().trim());

            int rows = applicantDao.saveApplicant(a);

            if (rows > 0) {
            	 System.out.println("Application saved"); 
                new Alert(Alert.AlertType.INFORMATION,
                        "Your application was saved.").showAndWait();
            } else {
            	System.out.println("Save failed");  
                new Alert(Alert.AlertType.ERROR,
                        "Error: application was not saved.").showAndWait();
            }
        });

        //read button logic
        readButton.setOnAction(e -> {
            try {
                var lines = applicantDao.readAllLines();
                resultsArea.setText(lines.isEmpty()
                        ? "No applications found."
                        : String.join("\n", lines));
            } catch (Exception ex) {
                ex.printStackTrace();
                resultsArea.setText("Error reading from database.");
            }
        });

        }
    }

