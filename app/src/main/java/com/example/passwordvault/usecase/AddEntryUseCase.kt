package com.example.passwordvault.usecase

import com.example.passwordvault.domain.Entry
import com.example.passwordvault.repository.EntryRepository

class AddEntryUseCase(private val repository: EntryRepository) {
    fun addEntry(entry: Entry) {
        repository.addEntry(entry)
    }
}