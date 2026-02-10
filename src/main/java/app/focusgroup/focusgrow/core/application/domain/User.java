package app.focusgroup.focusgrow.core.application.domain;

import lombok.Builder;

@Builder
public record User(long id,
                   String firstName,
                   String lastName,
                   String email,
                   String linkedIn,
                   String phoneNumber,
                   String telegram,
                   String website) {
}
