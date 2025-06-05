package lk.ijse.memoclips.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.memoclips.dto.PhotoStorageDto;
import lk.ijse.memoclips.dto.Tm.PhotoStorageTm;
import lk.ijse.memoclips.model.PhotoStorageModel;
import lk.ijse.memoclips.model.PhotographerModel;

import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ResourceBundle;

public class PhotoStoragePageController implements Initializable {
    public Label lblPhotoId;
    public TextField txtSessionId;
    public TextField txtUploadDate;
    public TextField txtUploadTime;

    public Button btnSave;
    public Button btnUpdate;
    public Button btnDelete;
    public Button btnReset;

    public TableView<PhotoStorageTm> tblPhotoStorage;
    public TableColumn<PhotoStorageTm,String> colPhotoId;
    public TableColumn<PhotoStorageTm,String> colSessionId;
    public TableColumn<PhotoStorageTm,String> colUploadDate;
    public TableColumn<PhotoStorageTm,String> colUploadTime;

    private final PhotoStorageModel photoStorageModel = new PhotoStorageModel();

    public void initialize(URL url, ResourceBundle resourceBundle) {
        colPhotoId.setCellValueFactory(new PropertyValueFactory<>("photoId"));
        colSessionId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        colUploadDate.setCellValueFactory(new PropertyValueFactory<>("uploadDate"));
        colUploadTime.setCellValueFactory(new PropertyValueFactory<>("uploadTime"));
        try {
            resetPage();
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Error").show();
        }

    }



    public void loadTableData() throws SQLException, ClassNotFoundException {
        tblPhotoStorage.setItems(FXCollections.observableArrayList(
                photoStorageModel.getAllPhotos().stream()
                        .map(photoStorageDto -> new PhotoStorageTm(
                                photoStorageDto.getPhotoId(),
                                photoStorageDto.getSessionId(),
                                photoStorageDto.getUploadDate(),
                                photoStorageDto.getUploadTime()
                        )).toList()
        ));
    }
    private void resetPage() {
        try {
            loadTableData();
            loadNextId();

            btnSave.setDisable(false);
            btnUpdate.setDisable(true);
            btnDelete.setDisable(true);

            txtSessionId.setText(null);
            txtUploadDate.setText(null);
            txtUploadTime.setText(null);
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Error").show();
        }
    }

    private void loadNextId() throws SQLException, ClassNotFoundException {
        String nextId= photoStorageModel.getNextPhotoId();
        lblPhotoId.setText(nextId);
    }

    public void btnSaveOnAction(ActionEvent actionEvent) {
        String photoId = lblPhotoId.getText();
        String sessionId = txtSessionId.getText();
        String uploadDate = txtUploadDate.getText();
        String uploadTime = txtUploadTime.getText();

        PhotoStorageDto photoStorageDto = new PhotoStorageDto(photoId, sessionId, uploadDate, uploadTime);
        try {
            boolean isSaved=photoStorageModel.savePhoto(photoStorageDto);
            if(isSaved){
                resetPage();
                new Alert(Alert.AlertType.INFORMATION,"Photo Saved").show();
            }else {
                new Alert(Alert.AlertType.ERROR,"Photo Saved Failed").show();
            }

        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Error").show();
        }

    }

    public void btnUpdateOnAction(ActionEvent actionEvent) {
        String photoId = lblPhotoId.getText();
        String sessionId = txtSessionId.getText();
        String uploadDate = txtUploadDate.getText();
        String uploadTime = txtUploadTime.getText();

        PhotoStorageDto photoStorageDto = new PhotoStorageDto(photoId, sessionId, uploadDate, uploadTime);
        try {
            boolean isUpdated=photoStorageModel.updatePhoto(photoStorageDto);
            if(isUpdated){
                resetPage();
                new Alert(Alert.AlertType.INFORMATION,"Customer Updated").show();
            }else {
                new Alert(Alert.AlertType.ERROR,"Customer Updated Failed").show();
            }

        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Error").show();
        }
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are You Sure?",
                ButtonType.YES,ButtonType.NO
        );
        Optional<ButtonType> result = alert.showAndWait();
        if(result.isPresent() && result.get() == ButtonType.YES){
            String photoId = lblPhotoId.getText();
            try {
                boolean isDeleted=photoStorageModel.deletePhoto(photoId);
                if(isDeleted){
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION,"Photo Deleted").show();
                }else {
                    new Alert(Alert.AlertType.ERROR,"Photo Deleted Failed").show();
                }

            }catch (Exception e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR,"Error").show();
            }
        }
    }

    public void btnResetOnAction(ActionEvent actionEvent) {
        resetPage();
    }

    public void OnClickTable(MouseEvent mouseEvent) {
        PhotoStorageTm  selectedPhoto=tblPhotoStorage.getSelectionModel().getSelectedItem();
        if (selectedPhoto != null) {
            lblPhotoId.setText(selectedPhoto.getPhotoId());
            txtSessionId.setText(selectedPhoto.getSessionId());
            txtUploadDate.setText(selectedPhoto.getUploadDate());
            txtUploadTime.setText(selectedPhoto.getUploadTime());

            btnSave.setDisable(true);
            btnUpdate.setDisable(false);
            btnDelete.setDisable(false);
        }
    }
}
