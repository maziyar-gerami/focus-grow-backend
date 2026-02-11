package app.focusgroup.focusgrow.core.application.service;

import app.focusgroup.focusgrow.core.application.error.exp.ResourceNotFoundException;
import app.focusgroup.focusgrow.core.application.port.in.CreateCoverLetterUseCase;
import app.focusgroup.focusgrow.core.application.port.out.coverletter.CreatePromptPort;
import app.focusgroup.focusgrow.core.application.port.out.coverletter.GenerateCoverLetterPort;
import app.focusgroup.focusgrow.core.application.port.out.userprofile.LoadUserPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static app.focusgroup.focusgrow.core.application.error.ErrorCodes.USER_NOT_FOUND;
import static app.focusgroup.focusgrow.core.common.MessageKeys.GENERATE_COVER_LETTER_PROMPT;

@Service
@RequiredArgsConstructor
public class CreateCoverLetterService implements CreateCoverLetterUseCase {

    private final static long ID = 1; //TODO: should fix after adding users

    private final LoadUserPort loadUserPort;
    private final CreatePromptPort createPromptPort;
    private final GenerateCoverLetterPort generateCoverLetterPort;

    @Override
    public Result create(Param param) {
        var user = loadUserPort.loadUser(ID).orElseThrow(() -> new ResourceNotFoundException(USER_NOT_FOUND));

        var prompt = createPromptPort.create(CreatePromptPort.Param.builder()
                .rawPrompt(GENERATE_COVER_LETTER_PROMPT)
                .jobDescription(param.getJobDescription())
                .extraNotes(param.getExtraNotes())
                .tone(param.getTone())
                .user(user)
                .build());

        var output = generateCoverLetterPort.generate(GenerateCoverLetterPort.Param.builder()
                .prompt(prompt)
                .jobDescription(param.getJobDescription())
                .extraNotes(param.getExtraNotes())
                .tone(param.getTone())
                .build()
        );

        return new Result(output);
    }
}
