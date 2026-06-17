package com.wipro.security;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class AuthRequest {
	private String email;
	private String password;

}
