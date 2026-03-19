package com.mensageria.user.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record UserRecordDTO (@NotBlank String name, @NotBlank @Valid String email){
}
