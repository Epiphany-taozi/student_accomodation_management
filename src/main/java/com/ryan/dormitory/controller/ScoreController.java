package com.ryan.dormitory.controller;

import com.ryan.dormitory.dao.DormDao;
import com.ryan.dormitory.dao.ScoreDao;
import com.ryan.dormitory.dao.StaffDao;
import com.ryan.dormitory.model.Dorm;
import com.ryan.dormitory.model.Staff;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class ScoreController {

    @FXML private ComboBox<Dorm> dormBox;
    @FXML private ComboBox<Staff> staffBox;
    @FXML private TextField scoreField;
    @FXML private DatePicker datePicker;

    @FXML private TableView<ScoreDao.DormScoreRow> scoreTable;
    @FXML private TableColumn<ScoreDao.DormScoreRow, Integer> idCol;
    @FXML private TableColumn<ScoreDao.DormScoreRow, Integer> dormIdCol;
    @FXML private TableColumn<ScoreDao.DormScoreRow, String> staffCol;
    @FXML private TableColumn<ScoreDao.DormScoreRow, Integer> scoreCol;
    @FXML private TableColumn<ScoreDao.DormScoreRow, LocalDate> dateCol;

    private final DormDao dormDao = new DormDao();
    private final StaffDao staffDao = new StaffDao();
    private final ScoreDao scoreDao = new ScoreDao();

    @FXML
    public void initialize() {
        datePicker.setValue(LocalDate.now());

        idCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        dormIdCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("dormId"));
        staffCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("staffName"));
        scoreCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("score"));
        dateCol.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("scoreDate"));

        refresh();
    }

    @FXML
    public void addScore() {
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
            new Alert(Alert.AlertType.WARNING, "分数必须是整数").showAndWait();
            return;
        }

        // ✅ 分数范围校验（可按你老师习惯改成 1~100）
        if (score < 0 || score > 100) {
            new Alert(Alert.AlertType.WARNING, "分数范围应为 0~100").showAndWait();
            return;
        }

        LocalDate date = datePicker.getValue();
        if (date == null) date = LocalDate.now();

        boolean ok = scoreDao.insert(dorm.getId(), staff.getId(), score, date);

        if (ok) {
            scoreField.clear();
            refresh();
        } else {
            new Alert(Alert.AlertType.ERROR, "录入失败，请查看控制台报错").showAndWait();
        }
    }

    @FXML
    public void refresh() {
        // ✅ 先记住当前选择，刷新后尽量还原
        Dorm selectedDorm = dormBox.getValue();
        Staff selectedStaff = staffBox.getValue();

        dormBox.setItems(FXCollections.observableArrayList(dormDao.findAll()));
        staffBox.setItems(FXCollections.observableArrayList(staffDao.findAll()));

        // 尝试还原选择（按 id 匹配）
        if (selectedDorm != null) {
            dormBox.getItems().stream()
                    .filter(d -> d.getId() == selectedDorm.getId())
                    .findFirst()
                    .ifPresent(dormBox::setValue);
        }
        if (selectedStaff != null) {
            staffBox.getItems().stream()
                    .filter(s -> s.getId() == selectedStaff.getId())
                    .findFirst()
                    .ifPresent(staffBox::setValue);
        }

        scoreTable.setItems(FXCollections.observableArrayList(scoreDao.findAllWithStaff()));
    }
}
