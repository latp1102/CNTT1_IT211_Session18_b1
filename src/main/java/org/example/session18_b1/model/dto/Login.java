package org.example.session18_b1.model.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Login {
    private String email;
    private String password;
}
