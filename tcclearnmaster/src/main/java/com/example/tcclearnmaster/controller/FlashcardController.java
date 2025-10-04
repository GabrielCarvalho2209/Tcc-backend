package com.example.tcclearnmaster.controller;

import com.example.tcclearnmaster.model.entity.Flashcard;
import com.example.tcclearnmaster.model.repository.FlashcardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/flashcard")
public class FlashcardController {

    @Autowired
    private FlashcardRepository flashcardRepository;

    @GetMapping
    public List<Flashcard> findAll() {
        return flashcardRepository.findAll();
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, "application/json;charset=UTF-8"})
    public Flashcard create(@RequestBody Flashcard flashcard) {
        return flashcardRepository.save(flashcard);
    }
}

