package com.audiobooks.audiobooks_manager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.audiobooks.audiobooks_manager.model.Audiobook;
import com.audiobooks.audiobooks_manager.service.AudiobookService;

@Controller
@RequestMapping("/audiobooks")
public class AudiobookController {

    private final AudiobookService audiobookService;

    public AudiobookController(AudiobookService audiobookService) {
        this.audiobookService = audiobookService;
    }

    // List all audiobooks
    @GetMapping
    public String listAudiobooks(Model model) {
        model.addAttribute("audiobooks", audiobookService.getAllAudiobooks());
        return "list";
    }

    // Show form to add a new audiobook
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("audiobook", new Audiobook());
        return "add";
    }

    // Handle form submission to add a new audiobook
    @PostMapping("/add")
    public String addAudiobook(@ModelAttribute Audiobook audiobook) {
        audiobookService.saveAudiobook(audiobook);
        return "redirect:/audiobooks";
    }

    // Show form to edit an existing audiobook
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Audiobook audiobook = audiobookService.getAudiobookById(id);
        if (audiobook != null) {
            model.addAttribute("audiobook", audiobook);
            return "edit";
        }
        return "redirect:/audiobooks";
    }

    // Handle form submission to update an existing audiobook
    @PostMapping("/edit/{id}")
    public String editAudiobook(@PathVariable Long id, @ModelAttribute Audiobook audiobook) {
        audiobook.setId(id);
        audiobookService.saveAudiobook(audiobook);
        return "redirect:/audiobooks";
    }

    // Handle request to delete an audiobook
    @GetMapping("/delete/{id}")
    public String deleteAudiobook(@PathVariable Long id) {
        audiobookService.deleteAudiobook(id);
        return "redirect:/audiobooks";
    }

    // View details of a specific audiobook
    @GetMapping("/{id}")
    public String viewAudiobook(@PathVariable Long id, Model model) {
        Audiobook audiobook = audiobookService.getAudiobookById(id);
        if (audiobook != null) {
            model.addAttribute("audiobook", audiobook);
            return "details";
        }
        return "redirect:/audiobooks";
    }
}