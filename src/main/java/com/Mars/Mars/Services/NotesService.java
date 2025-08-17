package com.Mars.Mars.Services;

import com.Mars.Mars.DTO.NotesRequest;
import com.Mars.Mars.DTO.NotesResponse;

public interface NotesService {
    NotesResponse createNote(NotesRequest input);
}
