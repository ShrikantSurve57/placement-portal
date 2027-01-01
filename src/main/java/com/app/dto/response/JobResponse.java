package com.app.dto.response;

import java.time.LocalDate;
import java.util.Set;

// id | companyName | title | description | packageLpa,
//minCgpa | maxBacklogs | lastDate | eligibleBranches
public record JobResponse(Long id, String companyName, String title, String description, double packageLpa,
		double minCgpa, int maxBacklogs, LocalDate lastDate, Set<String> eligibleBranches) {

}
