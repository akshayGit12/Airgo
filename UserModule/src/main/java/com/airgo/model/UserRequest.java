package com.airgo.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

	private String firstName;
	private String lastName;

	@NotBlank(message = "email cannot be empty")
	@Schema(description = "email", example = "enter the email")
	private String email;

	@NotBlank(message = "password cannot be empty")
	@Schema(description = "password", example = "enter the password")
	private String password;

	@Schema(format = "date", example = "1995-08-15", description = "YYYY-MM-DD")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthDate;
	private Long mobileNumber;
}
