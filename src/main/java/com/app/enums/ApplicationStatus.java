package com.app.enums;

public enum ApplicationStatus {
	APPLIED, SHORTLISTED, INTERVIEW, SELECTED, REJECTED;

	public boolean canMoveTo(ApplicationStatus next) {
		return switch (this) {
		case APPLIED -> next == SHORTLISTED || next == REJECTED;
		case SHORTLISTED -> next == INTERVIEW || next == REJECTED;
		case INTERVIEW -> next == SELECTED || next == REJECTED;
		case SELECTED, REJECTED -> false;
		};
	}
}
