package com.Mars.Mars.Services.ServiceImpls;

import com.Mars.Mars.DTO.NotesRequest;
import com.Mars.Mars.DTO.NotesResponse;
import com.Mars.Mars.Models.Notes;
import com.Mars.Mars.Repositories.NotesRepository;
import com.Mars.Mars.Services.NotesService;
import org.springframework.stereotype.Service;

@Service
public class NotesServiceImpl implements NotesService {
    private final NotesRepository notesRepository;

    public NotesServiceImpl(NotesRepository notesRepository){
        this.notesRepository = notesRepository;
    }
    @Override
    public NotesResponse createNote(NotesRequest input){
        NotesResponse response = new NotesResponse();
        try{
            Notes note = new Notes();
            note.setContent(input.getContent());
            note.setNoteDate(input.getDate());
            notesRepository.save(note);

            response.setSuccess(true);
            response.setMessage("Note created/updated successfully.");
            return  response;
        }catch(Exception ex){
            return null;
        }
    }
}
