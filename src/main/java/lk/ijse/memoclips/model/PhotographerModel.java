package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.PhotographerDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PhotographerModel {

    public boolean savePhotographer(PhotographerDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO photographer (photographerId, name, speciality, contact, availability) VALUES (?, ?, ?, ?, ?)",
                dto.getPhotographerId(),
                dto.getName(),
                dto.getSpeciality(),
                dto.getContact(),
                dto.getAvailability()
        );
    }

    public boolean updatePhotographer(PhotographerDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE photographer SET name = ?, speciality = ?, contact = ?, availability = ? WHERE photographerId = ?",
                dto.getName(),
                dto.getSpeciality(),
                dto.getContact(),
                dto.getAvailability(),
                dto.getPhotographerId()
        );
    }

    public boolean deletePhotographer(String photographerId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM photographer WHERE photographerId = ?", photographerId);
    }

    public PhotographerDto searchPhotographer(String photographerId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM photographer WHERE photographerId = ?", photographerId);
        if (rs.next()) {
            return new PhotographerDto(
                    rs.getString("photographerId"),
                    rs.getString("name"),
                    rs.getString("speciality"),
                    rs.getString("contact"),
                    rs.getString("availability")
            );
        }
        return null;
    }

    public ArrayList<PhotographerDto> getAllPhotographers() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM photographer");
        ArrayList<PhotographerDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new PhotographerDto(
                    rs.getString("photographerId"),
                    rs.getString("name"),
                    rs.getString("speciality"),
                    rs.getString("contact"),
                    rs.getString("availability")
            ));
        }
        return list;
    }

    public String getNextPhotographerId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT photographerId FROM photographer ORDER BY photographerId DESC LIMIT 1");
        String prefix = "PHO";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numericPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numericPart);
            return String.format(prefix + "%03d", number + 1);
        }

        return prefix + "001";
    }

    public ArrayList<String> getAllPhotographerIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT photographerId FROM photographer");
        ArrayList<String> ids = new ArrayList<>();
        while (rs.next()) {
            ids.add(rs.getString("photographerId"));
        }
        return ids;
    }
}
