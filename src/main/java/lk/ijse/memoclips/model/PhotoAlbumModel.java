package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.PhotoAlbumDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PhotoAlbumModel {

    public boolean savePhotoAlbum(PhotoAlbumDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO Photo_album (albumId, bookingId, albumType, price) VALUES (?, ?, ?, ?)",
                dto.getAlbumId(),
                dto.getBookingId(),
                dto.getAlbumType(),
                dto.getPrice()
        );
    }

    public boolean updatePhotoAlbum(PhotoAlbumDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE Photo_album SET bookingId = ?, albumType = ?, price = ? WHERE albumId = ?",
                dto.getBookingId(),
                dto.getAlbumType(),
                dto.getPrice(),
                dto.getAlbumId()
        );
    }

    public boolean deletePhotoAlbum(String albumId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Photo_album WHERE albumId = ?", albumId);
    }

    public PhotoAlbumDto searchPhotoAlbum(String albumId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Photo_album WHERE albumId = ?", albumId);
        if (rs.next()) {
            return new PhotoAlbumDto(
                    rs.getString("albumId"),
                    rs.getString("bookingId"),
                    rs.getString("albumType"),
                    rs.getString("price")
            );
        }
        return null;
    }

    public ArrayList<PhotoAlbumDto> getAllPhotoAlbums() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Photo_album");
        ArrayList<PhotoAlbumDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new PhotoAlbumDto(
                    rs.getString("albumId"),
                    rs.getString("bookingId"),
                    rs.getString("albumType"),
                    rs.getString("price")
            ));
        }
        return list;
    }

    public String getNextAlbumId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT albumId FROM Photo_album ORDER BY albumId DESC LIMIT 1");
        String prefix = "ALB";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numberPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numberPart);
            return String.format(prefix + "%03d", number + 1);
        }

        return prefix + "001";
    }

    public ArrayList<String> getAllAlbumIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT albumId FROM Photo_album");
        ArrayList<String> ids = new ArrayList<>();
        while (rs.next()) {
            ids.add(rs.getString("albumId"));
        }
        return ids;
    }
}
