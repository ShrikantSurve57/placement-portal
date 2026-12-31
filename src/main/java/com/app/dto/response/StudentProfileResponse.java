package com.app.dto.response;

import java.util.Set;

//no User entity here: it carries the password hash
public record StudentProfileResponse(String name, String email, String branch, double cgpa, int backlogs,
		Set<String> skills) {

}
