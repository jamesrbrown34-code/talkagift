package com.talkagift.domain

import kotlin.test.Test
import kotlin.test.assertEquals

class ParserServiceTest {
    private val parser = ParserService()

    @Test
    fun parsesTypicalVoiceInput() {
        val parsed = parser.parse("Mum birthday slippers around 30 quid", knownPeople = listOf("Mum", "Dad"))
        assertEquals("Mum", parsed.personName)
        assertEquals("birthday", parsed.eventType)
        assertEquals(30, parsed.budget)
    }
}
