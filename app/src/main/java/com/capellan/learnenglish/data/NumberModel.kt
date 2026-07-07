package com.capellan.learnenglish.data

data class NumberModel(
    val digits: Int,
    val nameEn: String
)

object NumberProvider {

    val numbersList: List<NumberModel> by lazy {
        (1..100).map { NumberModel(it, convertToEnglish(it)) }
    }

    private fun convertToEnglish(number: Int): String {
        val units = listOf("", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine")
        val teens = listOf("Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen")
        val tens = listOf("", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety")

        return when {
            number < 10 -> units[number]
            number in 10..19 -> teens[number - 10]
            number in 20..99 -> {
                val tenPart = tens[number / 10]
                val unitPart = units[number % 10]
                if (unitPart.isEmpty()) tenPart else "$tenPart-$unitPart"
            }
            number == 100 -> "One Hundred"
            else -> ""
        }
    }
}