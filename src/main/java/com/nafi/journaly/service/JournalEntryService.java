package com.nafi.journaly.service;

import com.nafi.journaly.entity.JournalEntry;
import com.nafi.journaly.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public JournalEntry saveEntry(JournalEntry entry) {
        entry.setCreatedAt(LocalDateTime.now());
        return journalEntryRepository.save(entry);
    }

    public List<JournalEntry> getAllEntries() {
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getEntryById(Long id) {
        return journalEntryRepository.findById(id);
    }

    public JournalEntry updateEntry(Long id, JournalEntry newEntryData) {
        Optional<JournalEntry> existingEntryOptional = journalEntryRepository.findById(id);

        if (existingEntryOptional.isPresent()) {
            JournalEntry existingEntry = existingEntryOptional.get();
            existingEntry.setTitle(newEntryData.getTitle());
            existingEntry.setContent(newEntryData.getContent());
            // Notice we intentionally do NOT update the 'createdAt' timestamp

            return journalEntryRepository.save(existingEntry);
        }
        return null;
    }

    public void deleteEntryById(Long id) {
        journalEntryRepository.deleteById(id);
    }
}