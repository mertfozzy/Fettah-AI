package com.mertologue.fettahai.data.repository

import java.util.Calendar

data class DailyVerse(val arabic: String, val translation: String, val reference: String)
data class DailyHadith(val text: String, val source: String)
data class DailyDua(val text: String, val reference: String = "")

object DailyContentRepository {

    private val verses = listOf(
        DailyVerse("فَإِنَّ مَعَ الْعُسْرِ يُسْرًا", "Şüphesiz her güçlükle beraber bir kolaylık vardır.", "İnşirah Suresi, 5"),
        DailyVerse("وَقُل رَّبِّ زِدْنِي عِلْمًا", "De ki: 'Rabbim, ilmimi artır.'", "Taha Suresi, 114"),
        DailyVerse("إِنَّ اللَّهَ مَعَ الصَّابِرِينَ", "Şüphesiz Allah sabredenlerle beraberdir.", "Bakara Suresi, 153"),
        DailyVerse("وَتَوَكَّلْ عَلَى اللَّهِ", "Allah'a tevekkül et.", "Ahzab Suresi, 3"),
        DailyVerse("ادْعُونِي أَسْتَجِبْ لَكُمْ", "Bana dua edin, size icabet edeyim.", "Mü'min Suresi, 60"),
        DailyVerse("لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ", "Allah'ın rahmetinden ümidinizi kesmeyin.", "Zümer Suresi, 53"),
        DailyVerse("رَبَّنَا آتِنَا فِي الدُّنْİYA حَسَنَةً", "Rabbimiz, bize dünyada da iyilik ver.", "Bakara Suresi, 201"),
        DailyVerse("وَاعْبُدْ رَبَّكَ حَتَّىٰ يَأْتِيَكَ الْيَقِينُ", "Sana ölüm gelinceye kadar Rabbine ibadet et.", "Hicr Suresi, 99"),
        DailyVerse("فَاذْكُرُونِي أَذْكُرْكُمْ", "Siz Beni anın, Ben de sizi anayım.", "Bakara Suresi, 152")
    )

    private val hadiths = listOf(
        DailyHadith("Ameller niyetlere göredir.", "Buhari, Müslim"),
        DailyHadith("Komşusu açken tok yatan bizden değildir.", "Hâkim"),
        DailyHadith("Sizin en hayırlınız, Kur'an'ı öğrenen ve öğreteninizdir.", "Buhari"),
        DailyHadith("Temizlik imanın yarısıdır.", "Müslim"),
        DailyHadith("Müslüman, elinden ve dilinden diğer Müslümanların emin olduğu kimsedir.", "Buhari, Müslim"),
        DailyHadith("Kolaylaştırınız, zorlaştırmayınız; müjdeleyiniz, nefret ettirmeyiniz.", "Buhari"),
        DailyHadith("Dua, ibadetin özüdür.", "Tirmizi")
    )

    private val duas = listOf(
        DailyDua("Allah'ım! Bize dünyada iyilik, ahirette de iyilik ver.", "Kur'an'dan"),
        DailyDua("Rabbim! Göğsümü genişlet, işimi kolaylaştır.", "Kur'an'dan"),
        DailyDua("Allah'ım! Faydasız ilimden Sana sığınırım.", "Hadis'ten"),
        DailyDua("Allah'ım! Kalbimi dinin üzere sabit kıl.", "Hadis'ten"),
        DailyDua("Allah'ım! Beni bağışla ve bana merhamet et.", "Hadis'ten")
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
