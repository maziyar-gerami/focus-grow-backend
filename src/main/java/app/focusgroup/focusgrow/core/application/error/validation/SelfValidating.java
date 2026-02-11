package app.focusgroup.focusgrow.core.application.error.validation;

import app.focusgroup.focusgrow.core.application.error.exp.ValidationException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.util.Collection;

import static org.apache.commons.collections4.CollectionUtils.isEmpty;

public abstract class SelfValidating<T> {

    private static final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
    private static final Validator validator = factory.getValidator();

    protected void validateSelf() {
        var violations = validator.validate((T) this);
        var notif = toNotification(violations);
        if (notif.hasErrors())
            throw new ValidationException(notif);
    }

    private static <T> Notification toNotification(Collection<ConstraintViolation<T>> violations) {
        if (isEmpty(violations))
            return new Notification();
        var notif = new Notification();
        violations.forEach(x -> notif.addError(x.getMessage()));
        return notif;
    }
}