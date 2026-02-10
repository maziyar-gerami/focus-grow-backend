package app.focusgroup.focusgrow.core.application.port.in;

import app.focusgroup.focusgrow.core.application.domain.Tone;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;

import static app.focusgroup.focusgrow.core.application.error.ErrorCodes.JOB_DESCRIPTION_REQUIRED;

public interface CreateCoverLetterUseCase {

    Result create(Param param);

    @Getter
    class Param {

        @NotNull
        String jobDescription;

        @Nullable
        String extraNotes;

        @NotNull
        @Enumerated
        Tone tone;

        @Builder
        public Param(String jobDescription, @Nullable String extraNotes, String tone) {
            this.jobDescription = jobDescription;
            this.extraNotes = extraNotes;
            this.tone = Tone.valueOf(tone);
        }
    }

    record Result(String output) {
    }
}
