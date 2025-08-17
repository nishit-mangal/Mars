package com.Mars.Mars.Repositories;

import com.Mars.Mars.Models.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface NotesRepository extends JpaRepository<Notes, Long> {
}
