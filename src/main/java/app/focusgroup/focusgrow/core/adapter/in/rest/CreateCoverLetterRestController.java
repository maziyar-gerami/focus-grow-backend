package app.focusgroup.focusgrow.core.adapter.in.rest;

import app.focusgroup.focusgrow.core.application.port.in.CreateCoverLetterUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CreateCoverLetterRestController {

    private final CreateCoverLetterUseCase useCase;

    @PostMapping("/documents/cover-letter")
    public ResponseEntity<CreateCoverLetterResponseDto> createCoverLetter(@RequestBody CreateCoverLetterRequestDto requestDto){
        var result = useCase.create(CreateCoverLetterUseCase.Param.builder()
                        .jobDescription(requestDto.jobDescription())
                        .extraNotes(requestDto.extraNotes())
                        .tone(requestDto.tone())
                .build());
        var response = CreateCoverLetterResponseDto.builder().result(result.output()).build();
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
