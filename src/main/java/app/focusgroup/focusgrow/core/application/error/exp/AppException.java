package app.focusgroup.focusgrow.core.application.error.exp;

import app.focusgroup.focusgrow.core.application.error.validation.Notification;
import lombok.Getter;


@Getter
public abstract class AppException extends RuntimeException {

	private final Notification notif;

	public AppException(String code) {
		this(new Notification.Error(code, null));
	}

	public AppException(String code, String message) {
		this(new Notification.Error(code, message));
	}

	public AppException(String code, Throwable cause) {
		super(code, cause);
		this.notif = new Notification().addError(code);
	}

	public AppException(Notification.Error error) {
		this(new Notification().addError(error));
	}

	public AppException(Notification notif) {
		this.notif = notif;
	}

	public abstract ErrorType getType();
}
