package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.AdminDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AdminModel {

    public static boolean saveAdmin(AdminDto adminDto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO admin VALUES (?, ?, ?, ? , ? )",
                adminDto.getAdminId(),
                adminDto.getName(),
                adminDto.getPassword(),
                adminDto.getRole(),
                adminDto.getEmail()
        );
    }

    public boolean updateAdmin(AdminDto adminDto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE admin SET name = ? , password = ? , role = ? , email= ? WHERE adminId = ?",
                adminDto.getName(),
                adminDto.getPassword(),
                adminDto.getRole(),
                adminDto.getEmail(),
                adminDto.getAdminId()
        );
    }

    public boolean deleteAdmin(String adminId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM admin WHERE adminId = ?", adminId);
    }

    public AdminDto searchAdmin(String adminId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM admin WHERE adminId = ?", adminId);
        if (rs.next()) {
            return new AdminDto(
                    rs.getString("adminId"),
                    rs.getString("name"),
                    rs.getString("password"),
                    rs.getString("role"),
                    rs.getString("email")
            );
        }
        return null;
    }

    public ArrayList<AdminDto> getAllAdmins() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM admin");
        ArrayList<AdminDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new AdminDto(
                    rs.getString("adminId"),
                    rs.getString("name"),
                    rs.getString("password"),
                    rs.getString("role"),
                    rs.getString("email")
            ));
        }
        return list;
    }

   /* public String getNextAdminId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT admin FROM Admin ORDER BY adminId DESC LIMIT 1");
        String prefix = "ADM";  // assuming USR001 format
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumString = lastId.substring(lastId.length());
            int num = Integer.parseInt(lastId.substring(lastIdNumString);  // skip "USR"
            int nextId = num + 1;
            String nextIdNumString = String.format()
            return String.format("USR%03d", nextId);
        }
        return "USR001";
    }*/

    public String getNextAdminId() throws SQLException , ClassNotFoundException{
        ResultSet resultSet = CrudUtil.execute("SELECT adminId FROM admin ORDER BY adminId DESC LIMIT 1");
        String tableString = "AMD";

        if(resultSet.next()){
            String lastId = resultSet.getString(1);
            String lastIdNumberString = lastId.substring(tableString.length());
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            String nextIdString = String.format(tableString + "%03d" , nextIdNumber);

            return nextIdString;
        }
        return tableString + "001";
    }

    public ArrayList<String> getAllAdminIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT admin_id FROM Admin");
        ArrayList<String> ids = new ArrayList<>();
        while (rs.next()) {
            ids.add(rs.getString("admin_id"));
        }
        return ids;
    }

    public String findAdminNameById(String adminId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT name FROM admin WHERE adminId = ?", adminId);
        if (rs.next()) {
            return rs.getString("name");
        }
        return null;
    }

    public boolean checkAdminLogin(String username, String password) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM admin WHERE name = ? AND password = ?",
                username,
                password
        );
        return rs.next();  // returns true if user exists
    }
}
