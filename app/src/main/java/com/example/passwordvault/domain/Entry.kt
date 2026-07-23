package com.example.passwordvault.domain

data class Entry(
    private val title: String,
    private val username: String,
    private val password: String,
    private val notes: String,
    private val createdAt: String,
    private val updatedAt: String
)
