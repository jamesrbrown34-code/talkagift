package com.talkagift.domain

import com.talkagift.data.ParsedGiftDraft

class ParserService {
    private val eventKeywords = mapOf(
        "birthday" to "birthday",
        "christmas" to "christmas",
        "xmas" to "christmas",
        "anniversary" to "anniversary"
    )

    fun parse(rawInput: String, knownPeople: List<String>): ParsedGiftDraft {
        val normalized = rawInput.lowercase().replace(Regex("[^a-z0-9£ ]"), " ").replace(Regex("\\s+"), " ").trim()
        val budget = extractBudget(normalized)
        val event = extractEvent(normalized)
        val person = extractPerson(normalized, knownPeople)
        val title = extractTitle(normalized, person, event, budget)

        return ParsedGiftDraft(
            personName = person.ifBlank { "Unknown" }.replaceFirstChar { it.uppercase() },
            eventType = event,
            title = title.ifBlank { normalized },
            budget = budget
        )
    }

    private fun extractBudget(text: String): Int? {
        val regex = Regex("(?:£)?(\\d{1,4})(?:\\s*(?:quid|pounds?))?")
        return regex.find(text)?.groupValues?.getOrNull(1)?.toIntOrNull()
    }

    private fun extractEvent(text: String): String =
        eventKeywords.entries.firstOrNull { text.contains(it.key) }?.value ?: "general"

    private fun extractPerson(text: String, knownPeople: List<String>): String {
        val known = knownPeople.firstOrNull { text.contains(it.lowercase()) }
        if (known != null) return known
        return text.split(" ").firstOrNull().orEmpty()
    }

    private fun extractTitle(text: String, person: String, event: String, budget: Int?): String {
        var title = text
            .replace(person.lowercase(), "")
            .replace(event, "")
            .replace(Regex("(?:£)?${budget ?: ""}(?:\\s*(?:quid|pounds?))?"), "")
            .replace(Regex("\\s+"), " ")
            .trim()

        if (title.startsWith("for ")) title = title.removePrefix("for ")
        return title
    }
}
