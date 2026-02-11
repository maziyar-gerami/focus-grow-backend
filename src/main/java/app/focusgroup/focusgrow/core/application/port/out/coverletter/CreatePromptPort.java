package app.focusgroup.focusgrow.core.application.port.out.coverletter;

import app.focusgroup.focusgrow.core.application.domain.Tone;
import app.focusgroup.focusgrow.core.application.domain.User;
import lombok.Builder;

public interface CreatePromptPort {

    String create(Param param);

    @Builder
    record Param(String rawPrompt,
                 String jobDescription,
                 Tone tone,
                 String extraNotes,
                 User user) {
    }
}
