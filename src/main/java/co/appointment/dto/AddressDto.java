package co.appointment.dto;

import co.appointment.shared.customAnnotations.ValidUuid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddressDto {

    @Size(max = 255, message = "Only 255 characters allowed for Address Line 1")
    @NotNull
    @NotEmpty
    private String addressLine1;

    @Size(max = 255, message = "Only 255 characters allowed for Address Line 2")
    @NotNull
    @NotEmpty
    private String addressLine2;

    @Size(max = 50, message = "Only 50 characters allowed for Suburb")
    @NotNull
    @NotEmpty
    private String suburb;

    @NotNull(message = "CityId cannot be null")
    @ValidUuid(message = "Invalid UUID format for city Id")
    private String cityId;

    @NotNull(message = "ProvinceId cannot be null")
    @ValidUuid(message = "Invalid UUID format for province Id")
    private String provinceId;

    @NotEmpty(message = "Postal Code cannot be empty")
    @NotNull(message = "Postal Code cannot be null")
    @NotBlank(message = "Postal Code cannot be blank")
    @Size(max = 10, message = "Only 10 characters allowed for Postal Code")
    @Pattern(regexp = "^[0-9]+$", message = "postalCode must contain numbers only")
    private String postalCode;
}
