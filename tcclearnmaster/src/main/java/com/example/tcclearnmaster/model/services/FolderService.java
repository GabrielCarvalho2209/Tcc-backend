package com.example.tcclearnmaster.model.services;

import com.example.tcclearnmaster.model.entity.Folder;
import com.example.tcclearnmaster.model.repository.FolderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FolderService {

    @Autowired
    private FolderRepository folderRepository;

    // Listar todas as pastas
    public List<Folder> findAll() {
        return folderRepository.findAll();
    }

    // Salvar uma pasta no banco
    public Folder save(Folder folder) {
        return folderRepository.save(folder);
    }


}
