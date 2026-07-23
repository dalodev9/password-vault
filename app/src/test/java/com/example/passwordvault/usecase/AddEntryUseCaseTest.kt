package com.example.passwordvault.usecase

import com.example.passwordvault.domain.Entry
import com.example.passwordvault.repository.EntryRepository
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class AddEntryUseCaseTest {
    private lateinit var SUT: AddEntryUseCase
    private lateinit var mockEntryRepository: EntryRepository

    @Before
    fun setUp() {
        mockEntryRepository = EntryRepositoryMock()
        SUT = AddEntryUseCase(mockEntryRepository)
    }

    @Test
    fun addEntry_callsEntryRepositoryAddEntry() {
        val entry = Entry(
            title = "Test Title",
            username = "Test Username",
            password = "Test Password",
            notes = "Test Notes",
            createdAt = "Test Created At",
            updatedAt = "Test Updated At"
        )

        SUT.addEntry(entry)
        assertEquals(entry, mockEntryRepository)
    }

    class EntryRepositoryMock : EntryRepository {
        var lastAddedEntry: Entry? = null
        override fun addEntry(entry: Entry) {
            lastAddedEntry = entry
        }
    }
}
