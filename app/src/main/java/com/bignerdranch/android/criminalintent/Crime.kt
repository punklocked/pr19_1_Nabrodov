package com.bignerdranch.android.criminalintent

import java.util.UUID
import java.util.Date

data class Crime(val id: UUID = UUID.randomUUID(), val date: Date = Date()) {
    lateinit var title: String
    var isSolved: Boolean = false
}