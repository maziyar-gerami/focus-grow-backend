package app.focusgroup.focusgrow.core.application.service;

import app.focusgroup.focusgrow.core.application.domain.Tone;
import app.focusgroup.focusgrow.core.application.port.out.coverletter.CreatePromptPort;
import app.focusgroup.focusgrow.core.application.port.out.coverletter.GenerateCoverLetterPort;
import app.focusgroup.focusgrow.core.application.port.out.userprofile.LoadUserPort;
import jakarta.validation.ValidationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Optional;
import java.util.function.Consumer;

import static app.focusgroup.focusgrow.core.application.port.in.CreateCoverLetterUseCase.*;
import static app.focusgroup.focusgrow.core.test.fixture.application.UserMother.createUser;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)
class CreateCoverLetterServiceTest {

    @InjectMocks
    private CreateCoverLetterService service;

    @Mock
    private LoadUserPort loadUserPort;
    @Mock private CreatePromptPort createPromptPort;
    @Mock private GenerateCoverLetterPort generateCoverLetterPort;

    @Captor private ArgumentCaptor<CreatePromptPort.Param> createPromptArgumentCaptor;
    @Captor private ArgumentCaptor<GenerateCoverLetterPort.Param> generateCaptor;

    @Test
    void create_whenUserNotFound_validationException() {
        var param = param(b -> {
        });

        doReturn(Optional.empty()).when(loadUserPort).loadUser(anyLong());

        assertThrows(ValidationException.class, () -> service.create(param));
    }

    @Test
    void create_whenEverythingIsOk() {
        var param = param(b -> {});
        var user = createUser(u -> {});
        var expectedPrompt = "This is a test prompt after placeholder replacement";
        var expectedCoverLetter = "GENERATED_COVER_LETTER";

        doReturn(Optional.of(user)).when(loadUserPort).loadUser(anyLong());
        doReturn(expectedPrompt).when(createPromptPort).create(any());
        doReturn(expectedCoverLetter).when(generateCoverLetterPort).generate(any());

        var result = service.create(param);

        verify(createPromptPort).create(createPromptArgumentCaptor.capture());
        var capturedParam = createPromptArgumentCaptor.getValue();
        assertEquals(param.getJobDescription(), capturedParam.jobDescription());
        assertEquals(Tone.PROFESSIONAL, capturedParam.tone());
        assertEquals(param.getExtraNotes(), capturedParam.extraNotes());

        verify(generateCoverLetterPort).generate(generateCaptor.capture());
        assertEquals(expectedPrompt, generateCaptor.getValue().prompt());

        assertEquals(expectedCoverLetter, result.output());
    }

    private static Param param(Consumer<Param.ParamBuilder> changer) {
        var builder = builder();
        changer.accept(builder);
        return builder.build();
    }

    private static Param.ParamBuilder builder() {
        return Param.builder()
                .jobDescription("JobDescription")
                .tone("PROFESSIONAL")
                .extraNotes("extra notes");
    }
}