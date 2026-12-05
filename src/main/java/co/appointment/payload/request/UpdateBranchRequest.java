package co.appointment.payload.request;

import co.appointment.shared.customAnnotations.ValidUuid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UpdateBranchRequest extends CreateBranchRequest {

    @NotNull(message = "Branch Id cannot be null")
    @NotBlank
    @NotEmpty
    @ValidUuid(message = "Invalid UUID format for Branch Id")
    private String id;
}
