package lk.ijse.memoclips.model;

import lk.ijse.memoclips.dto.PaymentDto;
import lk.ijse.memoclips.utill.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentModel {

    public boolean savePayment(PaymentDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "INSERT INTO Payment (paymentId, invoiceId, amountPaid, paymentDate, paymentMethod) VALUES (?, ?, ?, ?, ?)",
                dto.getPaymentId(),
                dto.getInvoiceId(),
                dto.getAmountPaid(),
                dto.getPaymentDate(),
                dto.getPaymentMethod()
        );
    }

    public boolean updatePayment(PaymentDto dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute(
                "UPDATE payments SET invoiceId = ?, amountPaid = ?, paymentDate = ?, paymentMethod = ? WHERE paymentId = ?",
                dto.getInvoiceId(),
                dto.getAmountPaid(),
                dto.getPaymentDate(),
                dto.getPaymentMethod(),
                dto.getPaymentId()
        );
    }

    public boolean deletePayment(String paymentId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM payment WHERE paymentId = ?", paymentId);
    }

    public PaymentDto searchPayment(String paymentId) throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM payment WHERE paymentId = ?", paymentId);
        if (rs.next()) {
            return new PaymentDto(
                    rs.getString("paymentId"),
                    rs.getString("invoiceId"),
                    rs.getString("amountPaid"),
                    rs.getString("paymentDate"),
                    rs.getString("paymentMethod")
            );
        }
        return null;
    }

    public ArrayList<PaymentDto> getAllPayments() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT * FROM Payments");
        ArrayList<PaymentDto> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new PaymentDto(
                    rs.getString("paymentId"),
                    rs.getString("invoiceId"),
                    rs.getString("amountPaid"),
                    rs.getString("paymentDate"),
                    rs.getString("paymentMethod")
            ));
        }
        return list;
    }

    public String getNextPaymentId() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT paymentId FROM payments ORDER BY paymentId DESC LIMIT 1");
        String prefix = "PAY";

        if (rs.next()) {
            String lastId = rs.getString(1);
            String numberPart = lastId.substring(prefix.length());
            int number = Integer.parseInt(numberPart);
            return String.format(prefix + "%03d", number + 1);
        }

        return prefix + "001";
    }

    public ArrayList<String> getAllPaymentIds() throws SQLException, ClassNotFoundException {
        ResultSet rs = CrudUtil.execute("SELECT paymentId FROM payments");
        ArrayList<String> ids = new ArrayList<>();
        while (rs.next()) {
            ids.add(rs.getString(1));
        }
        return ids;
    }
}
