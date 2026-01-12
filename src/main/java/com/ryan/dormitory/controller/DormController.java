package com.ryan.dormitory.controller;

import com.ryan.dormitory.dao.DormDao;
import com.ryan.dormitory.model.Dorm;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class DormController {

    @FXML private TextField buildingField;
    @FXML private TextField roomField;

    @FXML private TableView<Dorm> dormTable;
    @FXML private TableColumn<Dorm, Integer> idCol;
    @FXML private TableColumn<Dorm, String> buildingCol;
    @FXML private TableColumn<Dorm, String> roomCol;

    private final DormDao dormDao = new DormDao();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        buildingCol.setCellValueFactory(new PropertyValueFactory<>("building"));
        roomCol.setCellValueFactory(new PropertyValueFactory<>("roomNo"));
        refresh();
    }

    @FXML
    public void addDorm() {
        String building = buildingField.getText();
        String room = roomField.getText();
        if (building == null || building.isBlank() || room == null || room.isBlank()) return;

        dormDao.insert(building.trim(), room.trim());
        buildingField.clear();
        roomField.clear();
        refresh();
    }

    @FXML
    public void refresh() {
        dormTable.setItems(FXCollections.observableArrayList(dormDao.findAll()));
    }
}
