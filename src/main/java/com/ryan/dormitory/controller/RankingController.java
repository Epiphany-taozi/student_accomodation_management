package com.ryan.dormitory.controller;

import com.ryan.dormitory.dao.RankingDao;
import com.ryan.dormitory.model.DormRanking;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class RankingController {

    @FXML private Label titleLabel;

    @FXML private TableView<DormRanking> table;

    @FXML private TableColumn<DormRanking, Number> rankCol;   // ✅ 新增
    @FXML private TableColumn<DormRanking, String> buildingCol;
    @FXML private TableColumn<DormRanking, String> roomCol;
    @FXML private TableColumn<DormRanking, Integer> scoreCol;

    private final RankingDao rankingDao = new RankingDao();

    @FXML
    public void initialize() {

        // ✅ 排名列：显示当前行号 + 1
        rankCol.setCellFactory(col -> new TableCell<>() {
    @Override
    protected void updateItem(Number item, boolean empty) {
        super.updateItem(item, empty);

        if (empty) {
            setText(null);
            setStyle("");
        } else {
            int rank = getIndex() + 1;

            // 前三名加星标
            if (rank == 1) {
                setText("🥇 " + rank);
            } else if (rank == 2) {
                setText("🥈 " + rank);
            } else if (rank == 3) {
                setText("🥉 " + rank);
            } else {
                setText(String.valueOf(rank));
            }
        }
    }
});


        buildingCol.setCellValueFactory(new PropertyValueFactory<>("building"));
        roomCol.setCellValueFactory(new PropertyValueFactory<>("roomNo"));
        scoreCol.setCellValueFactory(new PropertyValueFactory<>("totalScore"));

        
        table.setRowFactory(tv -> new javafx.scene.control.TableRow<>() {
    @Override
    protected void updateItem(DormRanking item, boolean empty) {
        super.updateItem(item, empty);

        if (item == null || empty) {
            setStyle("");
        } else {
            int rank = getIndex() + 1;
            if (rank <= 3) {
                // 前三名：加粗 + 淡金色背景
                setStyle("""
                    -fx-font-weight: bold;
                    -fx-background-color: #fff8dc;
                """);
            } else {
                setStyle("");
            }
        }
    }
});

        // 默认加载综合榜（如果你之前就是这样）
        loadScoreRanking();
    }

    @FXML
    public void loadScoreRanking() {
        if (titleLabel != null) titleLabel.setText("宿舍综合评分排行榜");
        table.setItems(FXCollections.observableArrayList(rankingDao.getScoreRanking()));
    }

    @FXML
    public void loadHygieneRanking() {
        if (titleLabel != null) titleLabel.setText("宿舍卫生检查排行榜");
        table.setItems(FXCollections.observableArrayList(rankingDao.getHygieneRanking()));
    }
}
