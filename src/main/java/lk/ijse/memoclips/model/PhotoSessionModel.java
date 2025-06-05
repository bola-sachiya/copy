package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.PhotoSessionDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PhotoSessionModel {

    public boolean savePhotoSession(PhotoSessionDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO Photo_session (sessionId, bookingId, photographerId, sessionType, duration) VALUES (?, ?, ?, ?, ?)",
                dto.getSessionId(),
                dto.getBookingId(),
                dto.getPhotographerId(),
                dto.getSessionType(),
                dto.getDuration()
        );
    }

    public boolean updatePhotoSession(PhotoSessionDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE Photo_session SET bookingId = ?, photographerId = ?, sessionType = ?, duration = ? WHERE sessionId = ?",
                dto.getBookingId(),
                dto.getPhotographerId(),
                dto.getSessionType(),
                dto.getDuration(),
                dto.getSessionId()
        );
    }

    public boolean deletePhotoSession(String sessionId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Photo_session WHERE sessionId = ?", sessionId);
    }

    public PhotoSessionDto searchPhotoSession(String sessionId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Photo_session WHERE sessionId = ?", sessionId);
        if (rs.next()) {
            return new PhotoSessionDto(
                    rs.getString("sessionId"),
                    rs.getString("bookingId"),
                    rs.getString("photographerId"),
                    rs.getString("sessionType"),
                    rs.getString("duration")
            );
        }
        return null;
    }

    public ArrayList<PhotoSessionDto> getAllPhotoSessions() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Photo_session");
        ArrayList<PhotoSessionDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new PhotoSessionDto(
                    rs.getString("sessionId"),
                    rs.getString("bookingId"),
                    rs.getString("photographerId"),
                    rs.getString("sessionType"),
                    rs.getString("duration")
            ));
        }
        return list;
    }

    public String getNextSessionId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT sessionId FROM Photo_session ORDER BY sessionId DESC LIMIT 1");
        String prefix = "PHS";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numericPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numericPart);
            return String.format(prefix + "%03d", number + 1);
        }

        return prefix + "001";
    }

    public ArrayList<String> getAllSessionIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT sessionId FROM Photo_session");
        ArrayList<String> ids = new ArrayList<>();
        while (rs.next()) {
            ids.add(rs.getString("sessionId"));
        }
        return ids;
    }
}
