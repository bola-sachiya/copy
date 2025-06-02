package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.ItemDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ItemModel {

    public boolean saveItem(ItemDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO item (itemId, name, quantity, lastUpdateDate, supplierId) VALUES (?, ?, ?, ?, ?)",
                dto.getItemId(),
                dto.getItemName(),
                dto.getQuantity(),
                dto.getLastUpdateDate(),
                dto.getSupplierId()
        );
    }

    public boolean updateItem(ItemDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE item SET name = ?, quantity = ?, lastUpdateDate = ?, supplierId = ? WHERE itemId = ?",
                dto.getItemName(),
                dto.getQuantity(),
                dto.getLastUpdateDate(),
                dto.getSupplierId(),
                dto.getItemId()
        );
    }

    public boolean deleteItem(String itemId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM item WHERE itemId = ?", itemId);
    }

    public ItemDto searchItem(String itemId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM item WHERE item_id = ?", itemId);
        if (rs.next()) {
            return new ItemDto(
                    rs.getString("item_id"),
                    rs.getString("name"),
                    rs.getString("quantity"),
                    rs.getString("last_updated_date"),
                    rs.getString("supplier_id")
            );
        }
        return null;
    }

    public ArrayList<ItemDto> getAllItems() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM item");
        ArrayList<ItemDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new ItemDto(
                    rs.getString(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5)
            ));
        }
        return list;
    }

    public String getNextItemId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT itemId FROM item ORDER BY itemId DESC LIMIT 1");
        String prefix = "ITM";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numberPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numberPart);
            return String.format(prefix + "%03d", number + 1);
        }

        return prefix + "001";
    }

    public ArrayList<String> getAllItemIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT item_id FROM item");
        ArrayList<String> list = new ArrayList<>();
        while (rs.next()) {
            list.add(rs.getString(1));
        }
        return list;
    }
}
