package com.example.tcclearnmaster.model.services;

import com.example.tcclearnmaster.model.entity.Flashcard;
import com.example.tcclearnmaster.model.repository.FlashcardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlashcardService {

    @Autowired
    private FlashcardRepository flashcardRepository;

    // Listar todos os flashcards
    public List<Flashcard> findAll() {
        return flashcardRepository.findAll();
    }

    // Salvar um flashcard no banco
    public Flashcard save(Flashcard flashcard) {
        return flashcardRepository.save(flashcard);
    }


}
