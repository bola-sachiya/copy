package lk.ijse.memoclips.dto.Tm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data


public class PhotoStorageTm {
    private String photoId;
    private String sessionId;
    private String uploadDate;
    private String uploadTime;

}
