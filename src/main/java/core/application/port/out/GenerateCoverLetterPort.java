package core.application.port.out;

import core.application.domain.Tone;
import lombok.Builder;

public interface GenerateCoverLetterPort {

    String generate(Param param);

    @Builder
    record Param(String jobDescription,
                 String extraNotes,
                 Tone tone) {

    }
}
