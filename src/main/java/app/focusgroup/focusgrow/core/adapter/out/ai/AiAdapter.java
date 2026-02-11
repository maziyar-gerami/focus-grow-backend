package app.focusgroup.focusgrow.core.adapter.out.ai;

import app.focusgroup.focusgrow.core.application.port.out.coverletter.CreatePromptPort;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import app.focusgroup.focusgrow.core.application.port.out.coverletter.GenerateCoverLetterPort;
import com.openai.models.responses.ResponseOutputText;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AiAdapter implements GenerateCoverLetterPort, CreatePromptPort {

    private final MessageSource messageSource;

    @Override
    public String create(CreatePromptPort.Param param) {
        var prompt = messageSource.getMessage(param.rawPrompt(), null, LocaleContextHolder.getLocale());
        return prompt
                .replace("{{JOB_DESCRIPTION}}", param.jobDescription())
                .replace("{{TONE}}", param.tone().name())
                .replace("{{USER_PROFILE}}", param.user().toString())
                .replace("{{EXTRA_NOTES}}",
                        Optional.of(param.extraNotes()).orElse(""));
    }

    @Override
    public String generate(GenerateCoverLetterPort.Param param) {

        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ResponseCreateParams params = ResponseCreateParams.builder()
                .input(param.prompt())
                .model("gpt-5-nano")
                .build();

        Response response = client.responses().create(params);
        return extractText(response);
    }

    private String extractText(Response response) {
        return response.output().stream()
                .flatMap(o -> o.message().stream())
                .flatMap(m -> m.content().stream())
                .flatMap(c -> c.outputText().stream())
                .map(ResponseOutputText::text)
                .findFirst()
                .orElse("");
    }
}

