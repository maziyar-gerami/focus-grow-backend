package app.focusgroup.focusgrow.core.application.error.validation;

import jakarta.annotation.Nullable;
import lombok.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Value
public class Notification {

	List<Error> errors = new ArrayList<>();

	public Notification addNotif(Notification notif) {
		if (notif.hasErrors())
			notif.errors.forEach(this::addError);
		return this;
	}

	public Notification addError(String code) {
		return addError(code, null);
	}

	public Notification addError(String code, String message) {
		return addError(new Error(code, message));
	}

	public Notification addError(Error error) {
		errors.add(error);
		return this;
	}

	public boolean hasErrors() {
		return !errors.isEmpty();
	}

	public Stream<Error> errorsStream() {
		return errors.stream();
	}

	public Error getFirst() {
		return errors.getFirst();
	}

	public record Error(String code, @Nullable String message) {
	}
}
