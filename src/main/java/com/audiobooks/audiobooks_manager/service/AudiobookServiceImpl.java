package com.audiobooks.audiobooks_manager.service;

import java.util.List;
import com.audiobooks.audiobooks_manager.model.Audiobook;
import org.springframework.stereotype.Service;
import com.audiobooks.audiobooks_manager.repository.AudiobookRepository;

@Service
public class AudiobookServiceImpl implements AudiobookService {
    private final AudiobookRepository audiobookRepository;

    // Constructor injection of the repository
    public AudiobookServiceImpl(AudiobookRepository audiobookRepository) {
        this.audiobookRepository = audiobookRepository;
    }

    // List all audiobooks
    @Override
    public List<Audiobook> getAllAudiobooks() {
        return audiobookRepository.findAll();
    }

    // Get a single audiobook by ID
    @Override
    public Audiobook getAudiobookById(Long id) {
        return audiobookRepository.findById(id).orElse(null);
    }

    // Save an audiobook (for both create and update)
    @Override
    public void saveAudiobook(Audiobook audiobook) {
        audiobookRepository.save(audiobook);
    }

    // Delete an audiobook by ID
    @Override
    public void deleteAudiobook(Long id) {
        audiobookRepository.deleteById(id);
    }
}
