package app.focusgroup.focusgrow.core.application.port.in;

import app.focusgroup.focusgrow.core.application.domain.Tone;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;

import static app.focusgroup.focusgrow.core.application.error.ErrorCodes.*;

public interface CreateCoverLetterUseCase {

    int MIN_JOB_DESCRIPTION_SIZE = 20;
    int MAX_JOB_DESCRIPTION_SIZE = 500000000;
    int MAX_EXTRA_NOTE_SIZE = 500;

    Result create(Param param);

    @Getter
    class Param {

        @NotNull(message = JOB_DESCRIPTION_REQUIRED)
        @Size(min = MIN_JOB_DESCRIPTION_SIZE, max = MAX_JOB_DESCRIPTION_SIZE,
                message = "Job description must be between {min} and {max} characters")
        String jobDescription;

        @Nullable
        @Size(max = MAX_EXTRA_NOTE_SIZE, message = EXTRA_NOTE_MAX_SIZE_VIOLATE)
        String extraNotes;

        @NotNull(message = TONE_NOT_VALID)
        Tone tone;

        @Builder
        public Param(String jobDescription, @Nullable String extraNotes, String tone) {
            this.jobDescription = jobDescription == null || jobDescription.strip().isBlank() ? null : jobDescription.strip();
            this.extraNotes = extraNotes == null || extraNotes.strip().isBlank() ? null : extraNotes.strip();
            this.tone = Tone.parseTone(tone);
        }
    }

    record Result(String output) {
    }
}
