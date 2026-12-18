package org.example.msuserhotelreservationidtech.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GlobalExceptionResponse {
    String message;
    String code;
}
