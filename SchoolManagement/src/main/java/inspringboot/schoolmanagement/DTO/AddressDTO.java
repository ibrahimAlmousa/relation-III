package inspringboot.schoolmanagement.DTO;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    @NotEmpty
    private String area;

    @NotEmpty
    private String street;

    @NotEmpty
    private String buildingNumber;
}
