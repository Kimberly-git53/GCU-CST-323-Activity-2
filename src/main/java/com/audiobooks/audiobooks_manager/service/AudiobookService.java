package com.audiobooks.audiobooks_manager.service;

import java.util.List;

import com.audiobooks.audiobooks_manager.model.Audiobook;

public interface AudiobookService {
    List<Audiobook> getAllAudiobooks();
    Audiobook getAudiobookById(Long id);
    void saveAudiobook(Audiobook audiobook);
    void deleteAudiobook(Long id);
}
