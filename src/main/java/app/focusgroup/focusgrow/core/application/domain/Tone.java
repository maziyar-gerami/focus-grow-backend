package app.focusgroup.focusgrow.core.application.domain;

import jakarta.validation.ValidationException;

import static app.focusgroup.focusgrow.core.application.error.ErrorCodes.TONE_NOT_VALID;

public enum Tone {
    SAME_AS_DESCRIPTION,
    VERY_FORMAL,
    PROFESSIONAL,
    CASUAL,
    CONFIDENT,
    ENTHUSIASTIC,
    CONVERSATIONAL,
    MINIMALISTIC;

    public static Tone parseTone(String tone) {
        try {
            return Tone.valueOf(tone.toUpperCase());
        } catch (Exception e) {
            throw new ValidationException(TONE_NOT_VALID);
        }
    }
}
