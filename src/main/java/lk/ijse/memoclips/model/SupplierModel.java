package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.SupplierDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplierModel {

    public boolean saveSupplier(SupplierDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO Supplier (supplierId, name, contact, supplyQuantity) VALUES (?, ?, ?, ?)",
                dto.getSupplierId(),
                dto.getName(),
                dto.getContact(),
                dto.getSupplyQuantity()
        );
    }

    public boolean updateSupplier(SupplierDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE Supplier SET name = ?, contact = ?, supplyQuantity = ? WHERE supplierId = ?",
                dto.getName(),
                dto.getContact(),
                dto.getSupplyQuantity(),
                dto.getSupplierId()
        );
    }

    public boolean deleteSupplier(String supplierId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Supplier WHERE supplierId = ?", supplierId);
    }

    public SupplierDto searchSupplier(String supplierId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Supplier WHERE supplierId = ?", supplierId);
        if (rs.next()) {
            return new SupplierDto(
                    rs.getString("supplierId"),
                    rs.getString("name"),
                    rs.getString("contact"),
                    rs.getString("supplyQuantity")
            );
        }
        return null;
    }

    public ArrayList<SupplierDto> getAllSuppliers() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Supplier");
        ArrayList<SupplierDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new SupplierDto(
                    rs.getString("supplierId"),
                    rs.getString("name"),
                    rs.getString("contact"),
                    rs.getString("supplyQuantity")
            ));
        }
        return list;
    }

    public String getNextSupplierId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT supplierId FROM Supplier ORDER BY supplierId DESC LIMIT 1");
        String prefix = "SUP";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numericPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numericPart);
            return String.format(prefix + "%03d", number + 1);
        }
        return prefix + "001";
    }

    public ArrayList<String> getAllSupplierIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT supplierId FROM Supplier");
        ArrayList<String> list = new ArrayList<>();
        while (rs.next()) {
            list.add(rs.getString("supplierId"));
        }
        return list;
    }
}
