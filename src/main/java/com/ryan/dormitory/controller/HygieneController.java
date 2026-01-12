package com.ryan.dormitory.controller;

import com.ryan.dormitory.dao.DormDao;
import com.ryan.dormitory.dao.HygieneDao;
import com.ryan.dormitory.dao.StaffDao;
import com.ryan.dormitory.model.Dorm;
import com.ryan.dormitory.model.Staff;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class HygieneController {

    @FXML private ComboBox<Dorm> dormBox;
    @FXML private ComboBox<Staff> staffBox;

    @FXML private TextField scoreField;
    @FXML private DatePicker datePicker;

    @FXML private TableView<HygieneDao.HygieneRow> table;
    @FXML private TableColumn<HygieneDao.HygieneRow, Integer> idCol;
    @FXML private TableColumn<HygieneDao.HygieneRow, Integer> dormIdCol;
    @FXML private TableColumn<HygieneDao.HygieneRow, String> staffCol;
    @FXML private TableColumn<HygieneDao.HygieneRow, Integer> scoreCol;
    @FXML private TableColumn<HygieneDao.HygieneRow, LocalDate> dateCol;

    private final DormDao dormDao = new DormDao();
    private final StaffDao staffDao = new StaffDao();
    private final HygieneDao hygieneDao = new HygieneDao();

    @FXML
    public void initialize() {

        dormBox.setItems(FXCollections.observableArrayList(dormDao.findAll()));
        staffBox.setItems(FXCollections.observableArrayList(staffDao.findAll()));
        datePicker.setValue(LocalDate.now());

        idCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        dormIdCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dormId"));
        staffCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("staffName"));
        scoreCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("score"));
        dateCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("checkDate"));

        refresh();
    }

    @FXML
    public void addCheck() {

        Dorm dorm = dormBox.getValue();
        Staff staff = staffBox.getValue();
        if (dorm == null || staff == null) {
            new Alert(Alert.AlertType.WARNING, "请先选择宿舍和管理人员").showAndWait();
            return;
        }

        int score;
        try {
            score = Integer.parseInt(scoreField.getText().trim());
        } catch (Exception e) {
            new Alert(Alert.AlertType.WARNING, "卫生分必须是整数").showAndWait();
            return;
        }

        LocalDate date = datePicker.getValue();
        if (date == null) date = LocalDate.now();

        boolean ok = hygieneDao.insert(dorm.getId(), staff.getId(), score, date);

        if (ok) {
            scoreField.clear();
            refresh();
        } else {
            new Alert(Alert.AlertType.ERROR, "录入失败，请查看控制台报错").showAndWait();
        }
    }

    @FXML
    public void refresh() {
        table.setItems(FXCollections.observableArrayList(hygieneDao.findAllWithStaff()));

        // 宿舍/人员可能新增，顺带刷新下拉框
        dormBox.setItems(FXCollections.observableArrayList(dormDao.findAll()));
        staffBox.setItems(FXCollections.observableArrayList(staffDao.findAll()));
    }
}
