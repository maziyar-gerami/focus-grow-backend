package app.focusgroup.focusgrow.core.application.domain;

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
            return null;
        }
    }
}
