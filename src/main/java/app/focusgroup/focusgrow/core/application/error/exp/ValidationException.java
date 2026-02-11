package app.focusgroup.focusgrow.core.application.error.exp;


import app.focusgroup.focusgrow.core.application.error.validation.Notification;

public class ValidationException extends AppException {

	public ValidationException(String code) {
		super(code);
	}

	public ValidationException(Notification notif) {
		super(notif);
	}

	@Override
	public ErrorType getType() {
		return ErrorType.VALIDATION;
	}
}
