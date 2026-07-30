package elysiumMensPg.Mens.PG.App.DTO;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GuestDTO
{
    private Long id;

    @NotBlank(message = "Last Name is required")
    private String lastName;

    @NotBlank(message = "First Name is required")
    private String firstName;

    @NotNull(message = "Mobile Number is required")
    @Digits(integer = 10, fraction = 0, message = "Mobile number must be 10 digits")
    private Long mobileNumber;


    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email")
    private String email;


    private boolean paidRent;
}
