package com.talkagift.domain

class QueryBuilder {
    fun buildQuery(title: String, budget: Int?): String {
        val cleanTitle = title.trim()
        return if (budget != null) "$cleanTitle under £$budget" else cleanTitle
    }

    fun amazonUrl(query: String): String =
        "https://www.amazon.co.uk/s?k=${query.replace(" ", "+")}"

    fun googleUrl(query: String): String =
        "https://www.google.com/search?q=${query.replace(" ", "+")}"
}
