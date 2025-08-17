package com.Mars.Mars.Controllers;

import com.Mars.Mars.DTO.MarsResponse;
import com.Mars.Mars.DTO.NotesRequest;
import com.Mars.Mars.DTO.NotesResponse;
import com.Mars.Mars.Services.NotesService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notes")
public class NotesController {
    private static final Logger logger = LoggerFactory.getLogger(NotesController.class);

    private final NotesService notesService;

    public NotesController(NotesService notesService){
        this.notesService = notesService;
    }

    @PostMapping
    public MarsResponse createNotes(@Valid @RequestBody NotesRequest input){
        try{
            NotesResponse response = notesService.createNote(input);
            if(response==null){
                logger.error("Unable to create notes for date {}", input.getDate());
                throw new RuntimeException(response.getMessage());
            }

            return new MarsResponse(true, response.getMessage());
        }catch(Exception e){
            logger.error("Error in fn::createOrUpdateNotes.\n" + e.getMessage());
            return MarsResponse.failure(e.getMessage());
        }
    }
}
