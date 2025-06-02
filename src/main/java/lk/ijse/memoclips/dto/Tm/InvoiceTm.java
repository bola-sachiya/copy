package lk.ijse.memoclips.dto.Tm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data



public class InvoiceTm {
    private String invoiceId;
    private String bookingId;
    private String amount;
    private String dueDate;
    private String PaymentStatus;
}
