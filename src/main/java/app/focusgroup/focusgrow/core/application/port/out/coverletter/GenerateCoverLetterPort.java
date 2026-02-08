package app.focusgroup.focusgrow.core.application.port.out.coverletter;

import app.focusgroup.focusgrow.core.application.domain.Tone;
import lombok.Builder;

public interface GenerateCoverLetterPort {

    String generate(Param param);

    @Builder
    record Param(String prompt,
                 String jobDescription,
                 String extraNotes,
                 Tone tone) {

    }
}
