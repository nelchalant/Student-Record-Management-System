package com.studentapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.ResultSet;
import java.sql.Statement;

public class Controller {
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtCourse;
    @FXML
    private ChoiceBox<YearLevel> cbYear;
    @FXML
    private TableView<Student> table;
    @FXML
    private TableColumn<Student, Integer> colId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colCourse;
    @FXML
    private TableColumn<Student, String> colYear;

    private ObservableList<Student> list = FXCollections.observableArrayList();
    private java.sql.Connection conn;
    private int selectedId = -1;

    @FXML
    public void initialize() {
        conn = DBConnection.connect();

        cbYear.getItems().addAll(YearLevel.values());

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCourse.setCellValueFactory(new PropertyValueFactory<>("course"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("yearLevel"));

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedId = newSelection.getId();
                txtName.setText(newSelection.getName());
                txtCourse.setText(newSelection.getCourse());

                String yearStr = newSelection.getYearLevel();
                for (YearLevel yl : YearLevel.values()) {
                    if (yl.toString().equals(yearStr)) {
                        cbYear.setValue(yl);
                        break;
                    }
                }
            }
        });

        loadData();
    }

    @FXML
    public void loadData() {
        list.clear();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("course"),
                    rs.getString("year_level")
                ));
            }
            table.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void addStudent() {
        String name = txtName.getText().trim();
        String course = txtCourse.getText().trim();
        YearLevel year = cbYear.getValue();

        if (name.isEmpty() || course.isEmpty() || year == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validation Error");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all fields");
            alert.showAndWait();
            return;
        }

        try {
            String sql = "INSERT INTO students(name, course, year_level) VALUES (?, ?, ?)";
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, course);
            pstmt.setString(3, year.toString());
            pstmt.executeUpdate();
            loadData();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void updateStudent() {
        if (selectedId == -1) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validation Error");
            alert.setHeaderText(null);
            alert.setContentText("Please select a student to update");
            alert.showAndWait();
            return;
        }

        String name = txtName.getText().trim();
        String course = txtCourse.getText().trim();
        YearLevel year = cbYear.getValue();

        if (name.isEmpty() || course.isEmpty() || year == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validation Error");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all fields");
            alert.showAndWait();
            return;
        }

        try {
            String sql = "UPDATE students SET name=?, course=?, year_level=? WHERE id=?";
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, course);
            pstmt.setString(3, year.toString());
            pstmt.setInt(4, selectedId);
            pstmt.executeUpdate();
            loadData();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void deleteStudent() {
        if (selectedId == -1) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validation Error");
            alert.setHeaderText(null);
            alert.setContentText("Please select a student to delete");
            alert.showAndWait();
            return;
        }

        try {
            String sql = "DELETE FROM students WHERE id=?";
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, selectedId);
            pstmt.executeUpdate();
            loadData();
            clearFields();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void clearFields() {
        txtName.clear();
        txtCourse.clear();
        cbYear.setValue(null);
        selectedId = -1;
    }
}