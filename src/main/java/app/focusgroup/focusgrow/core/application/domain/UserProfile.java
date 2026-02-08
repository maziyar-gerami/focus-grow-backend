package app.focusgroup.focusgrow.core.application.domain;

public record UserProfile(long id,
                          String firstName,
                          String lastName,
                          String email,
                          String linkedIn,
                          String phoneNumber,
                          String telegram,
                          String website) {
}
