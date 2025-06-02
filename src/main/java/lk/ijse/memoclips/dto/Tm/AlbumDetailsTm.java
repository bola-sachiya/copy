package lk.ijse.memoclips.dto.Tm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data


public class AlbumDetailsTm {
    private String detailId;
    private String albumId;
    private String numberOfPhotos;
    private String coverType;
    private String size;
    private String paperQuantity;

}
