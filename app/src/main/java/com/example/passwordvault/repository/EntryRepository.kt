package com.example.passwordvault.repository

import com.example.passwordvault.domain.Entry

interface EntryRepository {
    fun addEntry(entry: Entry)
}