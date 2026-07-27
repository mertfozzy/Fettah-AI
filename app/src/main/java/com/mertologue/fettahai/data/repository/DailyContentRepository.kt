package com.mertologue.fettahai.data.repository

import java.util.Calendar

data class DailyVerse(val arabic: String, val translation: String, val reference: String)
data class DailyHadith(val text: String, val source: String)
data class DailyDua(val text: String, val reference: String = "")

object DailyContentRepository {

    private val verses = listOf(
        DailyVerse("فَإِنَّ مَعَ الْعُسْرِ يُسْرًا", "Indeed, with hardship [will be] ease.", "Surah Al-Inshirah, 5"),
        DailyVerse("وَقُل رَّبِّ زِدْنِي عِلْمًا", "And say, 'My Lord, increase me in knowledge.'", "Surah Taha, 114"),
        DailyVerse("إِنَّ اللَّهَ مَعَ الصَّابِرِينَ", "Indeed, Allah is with the patient.", "Surah Al-Baqarah, 153"),
        DailyVerse("وَتَوَكَّلْ عَلَى اللَّهِ", "And rely upon Allah.", "Surah Al-Ahzab, 3"),
        DailyVerse("ادْعُونِي أَسْتَجِبْ لَكُمْ", "Call upon Me; I will respond to you.", "Surah Ghafir, 60"),
        DailyVerse("لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ", "Do not despair of the mercy of Allah.", "Surah Az-Zumar, 53"),
        DailyVerse("رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً", "Our Lord, give us in this world [that which is] good.", "Surah Al-Baqarah, 201"),
        DailyVerse("وَاعْبُدْ رَبَّكَ حَتَّىٰ يَأْتِيَكَ الْيَقِينُ", "And worship your Lord until there comes to you the certainty (death).", "Surah Al-Hijr, 99"),
        DailyVerse("فَاذْكُرُونِي أَذْكُرْكُمْ", "So remember Me; I will remember you.", "Surah Al-Baqarah, 152")
    )

    private val hadiths = listOf(
        DailyHadith("Actions are by intentions.", "Bukhari, Muslim"),
        DailyHadith("He is not a believer whose stomach is filled while his neighbor goes hungry.", "Hakim"),
        DailyHadith("The best among you are those who learn the Qur'an and teach it.", "Bukhari"),
        DailyHadith("Purity is half of faith.", "Muslim"),
        DailyHadith("A Muslim is one from whose tongue and hand other Muslims are safe.", "Bukhari, Muslim"),
        DailyHadith("Make things easy and do not make them difficult, cheer people up and do not become repulsive.", "Bukhari"),
        DailyHadith("Dua is the essence of worship.", "Tirmidhi")
    )

    private val duas = listOf(
        DailyDua("O Allah! Give us goodness in this world and goodness in the hereafter.", "From Qur'an"),
        DailyDua("My Lord! Expand for me my breast [with assurance] and ease for me my task.", "From Qur'an"),
        DailyDua("O Allah! I seek refuge in You from knowledge which does not benefit.", "From Hadith"),
        DailyDua("O Allah! Keep my heart firm upon Your religion.", "From Hadith"),
        DailyDua("O Allah! Forgive me and have mercy on me.", "From Hadith")
    )

    fun getDailyVerse(): DailyVerse {
        val index = getDayOfYearHash() % verses.size
        return verses[index]
    }

    fun getDailyHadith(): DailyHadith {
        val index = getDayOfYearHash() % hadiths.size
        return hadiths[index]
    }

    fun getDailyDua(): DailyDua {
        val index = getDayOfYearHash() % duas.size
        return duas[index]
    }

    private fun getDayOfYearHash(): Int {
        val calendar = Calendar.getInstance()
        return calendar.get(Calendar.DAY_OF_YEAR) + calendar.get(Calendar.YEAR)
    }
}
