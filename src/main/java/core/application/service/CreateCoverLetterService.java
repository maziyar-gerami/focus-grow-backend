package core.application.service;

import core.application.port.in.CreateCoverLetterUseCase;
import core.application.port.out.GenerateCoverLetterPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCoverLetterService implements CreateCoverLetterUseCase {

    private final GenerateCoverLetterPort generateCoverLetterPort;

    @Override
    public Result create(Param param) {
        var output = generateCoverLetterPort.generate(GenerateCoverLetterPort.Param.builder()
                .jobDescription(param.getJobDescription())
                .extraNotes(param.getExtraNotes())
                .tone(param.getTone())
                .build()
        );

        return new Result(output);
    }
}
