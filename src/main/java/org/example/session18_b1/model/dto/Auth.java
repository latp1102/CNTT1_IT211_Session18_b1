package org.example.session18_b1.model.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Auth {
    private String accessToken;
    private String refreshToken;
}
