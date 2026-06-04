package org.example.session18_b1.model.dto;

import jakarta.persistence.Column;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Register {
    private String phone;
    private String password;
    @Column(unique = true)
    private String email;
}
