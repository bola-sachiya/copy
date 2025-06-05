package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.PhotoStorageDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PhotoStorageModel {

    public boolean savePhoto(PhotoStorageDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO PhotoStorage (photoId, sessionId, uploadDate, uploadTime) VALUES (?, ?, ?, ?)",
                dto.getPhotoId(),
                dto.getSessionId(),
                dto.getUploadDate(),
                dto.getUploadTime()
        );
    }

    public boolean updatePhoto(PhotoStorageDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE PhotoStorage SET sessionId = ?, uploadDate = ?, uploadTime = ? WHERE photoId = ?",
                dto.getSessionId(),
                dto.getUploadDate(),
                dto.getUploadTime(),
                dto.getPhotoId()
        );
    }

    public boolean deletePhoto(String photoId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM PhotoStorage WHERE photoId = ?", photoId);
    }

    public PhotoStorageDto searchPhoto(String photoId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM PhotoStorage WHERE photoId = ?", photoId);
        if (rs.next()) {
            return new PhotoStorageDto(
                    rs.getString("photoId"),
                    rs.getString("sessionId"),
                    rs.getString("uploadDate"),
                    rs.getString("uploadTime")
            );
        }
        return null;
    }

    public ArrayList<PhotoStorageDto> getAllPhotos() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM PhotoStorage");
        ArrayList<PhotoStorageDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new PhotoStorageDto(
                    rs.getString("photoId"),
                    rs.getString("sessionId"),
                    rs.getString("uploadDate"),
                    rs.getString("uploadTime")
            ));
        }
        return list;
    }

    public String getNextPhotoId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT photoId FROM PhotoStorage ORDER BY photoId DESC LIMIT 1");
        String prefix = "PHO";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numericPart = lastId.substring(prefix.length()); // remove prefix
            int number = Integer.parseInt(numericPart);
            return String.format(prefix + "%03d", number + 1);
        }
        return prefix + "001";
    }

    public ArrayList<String> getAllPhotoIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT photoId FROM PhotoStorage");
        ArrayList<String> list = new ArrayList<>();
        while (rs.next()) {
            list.add(rs.getString("photoId"));
        }
        return list;
    }
}
