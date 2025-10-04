package com.example.tcclearnmaster.controller;

import com.example.tcclearnmaster.model.entity.Folder;
import com.example.tcclearnmaster.model.repository.FolderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/folder")
public class FolderController {

    @Autowired
    private FolderRepository folderRepository;

    @GetMapping
    public List<Folder> findAll() {
        return folderRepository.findAll();
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, "application/json;charset=UTF-8"})
    public Folder create(@RequestBody Folder folder) {
        return folderRepository.save(folder);
    }
}
