package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.AlbumDetailsDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AlbumDetailsModel {

    public boolean saveAlbumDetail(AlbumDetailsDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO Album_details (detailId, albumId, numberOfPhotos, coverType, size, paperQuantity) VALUES (?, ?, ?, ?, ?, ?)",
                dto.getDetailId(),
                dto.getAlbumId(),
                Integer.parseInt(dto.getNumberOfPhotos()),
                dto.getCoverType(),
                dto.getSize(),
                Integer.parseInt(dto.getPaperQuantity())
        );
    }

    public boolean updateAlbumDetail(AlbumDetailsDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE album_details SET albumId = ?, numberOfPhotos = ?, coverType = ?, size = ?, paperQuantity = ? WHERE detailId = ?",
               /* dto.getAlbumId(),
                Integer.parseInt(dto.getNumberOfPhotos()),
                dto.getCoverType(),
                dto.getSize(),
                Integer.parseInt(dto.getPaperQuantity()),
                dto.getDetailId()*/
                dto.getAlbumId(),
                dto.getNumberOfPhotos(),
                dto.getCoverType(),
                dto.getSize(),
                dto.getPaperQuantity(),
                dto.getDetailId()
        );
    }

    public boolean deleteAlbumDetail(String detailId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "DELETE FROM Album_details WHERE detailId = ?",
                detailId
        );
    }

    public AlbumDetailsDto searchAlbumDetail(String detailId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM Album_details WHERE detailId = ?",
                detailId
        );

        if (rs.next()) {
            return new AlbumDetailsDto(
                    rs.getString("detailId"),
                    rs.getString("albumId"),
                    String.valueOf(rs.getInt("numberOfPhotos")),
                    rs.getString("coverType"),
                    rs.getString("size"),
                    String.valueOf(rs.getInt("paperQuantity"))
            );
        }
        return null;
    }

    public ArrayList<AlbumDetailsDto> getAllAlbumDetails() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Album_details");
        ArrayList<AlbumDetailsDto> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new AlbumDetailsDto(
                    rs.getString("detailId"),
                    rs.getString("albumId"),
                    String.valueOf(rs.getInt("numberOfPhotos")),
                    rs.getString("coverType"),
                    rs.getString("size"),
                    String.valueOf(rs.getInt("paperQuantity"))
            ));
        }
        return list;
    }

    public String getNextDetailId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT detailId FROM Album_details ORDER BY detailId DESC LIMIT 1");
        if (rs.next()) {
            String lastId = rs.getString("detailId");
            int number = Integer.parseInt(lastId.replaceAll("[^0-9]", ""));
            return String.format("D%03d", number + 1);
        }
        return "D001";
    }

    public ArrayList<String> getAllDetailIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT detailId FROM Album_details");
        ArrayList<String> ids = new ArrayList<>();
        while (rs.next()) {
            ids.add(rs.getString("detailId"));
        }
        return ids;
    }
}

