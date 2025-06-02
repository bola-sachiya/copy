package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.InvoiceDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InvoiceModel {

    public boolean saveInvoice(InvoiceDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO Invoice (invoiceId, bookingId, amount, dueDate, paymentStatus) VALUES (?, ?, ?, ?, ?)",
                dto.getInvoiceId(),
                dto.getBookingId(),
                dto.getAmount(),
                dto.getDueDate(),
                dto.getPaymentStatus()
        );
    }

    public boolean updateInvoice(InvoiceDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE Invoice SET bookingId = ?, amount = ?, dueDate = ?, paymentStatus = ? WHERE invoiceId = ?",
                dto.getBookingId(),
                dto.getAmount(),
                dto.getDueDate(),
                dto.getPaymentStatus(),
                dto.getInvoiceId()
        );
    }

    public boolean deleteInvoice(String invoiceId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Invoice WHERE invoiceId = ?", invoiceId);
    }

    public InvoiceDto searchInvoice(String invoiceId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Invoice WHERE invoiceId = ?", invoiceId);
        if (rs.next()) {
            return new InvoiceDto(
                    rs.getString("invoiceId"),
                    rs.getString("bookingId"),
                    rs.getString("amount"),
                    rs.getString("dueDate"),
                    rs.getString("paymentStatus")
            );
        }
        return null;
    }

    public ArrayList<InvoiceDto> getAllInvoices() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Invoice");
        ArrayList<InvoiceDto> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new InvoiceDto(
                    rs.getString("invoiceId"),
                    rs.getString("bookingId"),
                    rs.getString("amount"),
                    rs.getString("dueDate"),
                    rs.getString("paymentStatus")
            ));
        }

        return list;
    }

    public String getNextInvoiceId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT invoiceId FROM Invoice ORDER BY invoiceId DESC LIMIT 1");
        String prefix = "INV";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numberPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numberPart);
            return String.format(prefix + "%03d", number + 1);
        }

        return prefix + "001";
    }

    public ArrayList<String> getAllInvoiceIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT invoiceId FROM Invoice");
        ArrayList<String> list = new ArrayList<>();

        while (rs.next()) {
            list.add(rs.getString(1));
        }

        return list;
    }

    public ArrayList<InvoiceDto> getInvoicesByBookingId(String bookingId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Invoice WHERE bookingId = ?", bookingId);
        ArrayList<InvoiceDto> list = new ArrayList<>();

        while (rs.next()) {
            list.add(new InvoiceDto(
                    rs.getString("invoiceId"),
                    rs.getString("bookingId"),
                    rs.getString("amount"),
                    rs.getString("dueDate"),
                    rs.getString("paymentStatus")
            ));
        }

        return list;
    }
}
