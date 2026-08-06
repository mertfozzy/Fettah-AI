package com.mertologue.fettahai.data.repository

import java.util.Calendar

data class DailyVerse(val arabic: String, val translation: String, val reference: String)
data class DailyHadith(val text: String, val source: String)
data class DailyDua(val text: String, val reference: String = "")
data class DailyAdvice(val text: String, val source: String = "Manevi Tavsiye")

object DailyContentRepository {

    private val verses = listOf(
        DailyVerse("فَإِنَّ مَعَ الْعُسْرِ يُسْرًا", "Şüphesiz her güçlükle beraber bir kolaylık vardır.", "İnşirah Suresi, 5"),
        DailyVerse("وَقُل رَّبِّ زِدْنِي عِلْمًا", "De ki: 'Rabbim, ilmimi artır.'", "Taha Suresi, 114"),
        DailyVerse("إِنَّ اللَّهَ مَعَ الصَّABİRِينَ", "Şüphesiz Allah sabredenlerle beraberdir.", "Bakara Suresi, 153"),
        DailyVerse("وَتَوَكَّلْ عَلَى اللَّهِ", "Allah'a tevekkül et.", "Ahzab Suresi, 3"),
        DailyVerse("ادْعُونِي أَسْتَجِبْ لَكُمْ", "Bana dua edin, size icabet edeyim.", "Mü'min Suresi, 60"),
        DailyVerse("لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ", "Allah'ın rahmetinden ümidinizi kesmeyin.", "Zümer Suresi, 53"),
        DailyVerse("رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً", "Rabbimiz, bize dünyada da iyilik ver.", "Bakara Suresi, 201"),
        DailyVerse("وَاعْبُدْ رَبَّكَ حَتَّىٰ يَأْتِيَكَ الْيَقِينُ", "Sana ölüm gelinceye kadar Rabbine ibadet et.", "Hicr Suresi, 99"),
        DailyVerse("فَاذْكُرُونِي أَذْكُرْكُمْ", "Siz Beni anın, Ben de sizi anayım.", "Bakara Suresi, 152"),
        DailyVerse("وَقُولُوا لِلنَّاسِ حُسْنًا", "İnsanlara güzel söz söyleyin.", "Bakara Suresi, 83"),
        DailyVerse("وَتَعَاوَنُوا عَلَى الْبِرِّ وَالتَّقْوَى", "İyilik ve takva üzerinde yardımlaşın.", "Maide Suresi, 2"),
        DailyVerse("وَأَحْسِنُوا إِنَّ اللَّهَ يُحِبُّ الْمُحْسِنِينَ", "İyilik edin, kuşkusuz Allah iyilik edenleri sever.", "Bakara Suresi, 195"),
        DailyVerse("إِنَّ أَكْرَمَكُمْ عِنْدَ اللَّهِ أَتْقَاكُمْ", "Allah katında en üstün olanınız, en takvalı olanınızdır.", "Hucurat Suresi, 13"),
        DailyVerse("يَا أَيُّهَا الَّذِينَ آمَنُوا اصْبِرُوا", "Ey iman edenler! Sabredin.", "Al-i İmran Suresi, 200"),
        DailyVerse("وَهُوَ مَعَكُمْ أَيْنَ مَا كُنْتُمْ", "Nerede olursanız olun, O sizinle beraberdir.", "Hadid Suresi, 4"),
        DailyVerse("أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ", "Bilin ki, kalpler ancak Allah'ı anmakla huzur bulur.", "Ra'd Suresi, 28"),
        DailyVerse("إِنَّ الصَّلَاةَ تَنْهَى عَنِ الْفَحْشَاءِ وَالْمُنْكَرِ", "Şüphesiz namaz, hayâsızlıktan ve kötülükten alıkoyar.", "Ankebut Suresi, 45"),
        DailyVerse("وَاللَّهُ يَعْلَمُ مَا فِي قُلُوبِكُمْ", "Allah, kalplerinizde olanı bilir.", "Ahzab Suresi, 51"),
        DailyVerse("فَاصْبِرْ صَبْرًا جَمِيلًا", "Öyleyse güzel bir sabırla sabret.", "Mearic Suresi, 5"),
        DailyVerse("وَسَارِعُوا إِلَى مَغْفِرَةٍ مِنْ رَبِّكُمْ", "Rabbinizin bağışlamasına koşun.", "Al-i İmran Suresi, 133"),
        DailyVerse("إِنَّ اللَّهَ يُحِبُّ التَّوَّابِينَ", "Şüphesiz Allah tövbe edenleri sever.", "Bakara Suresi, 222"),
        DailyVerse("وَخُلِقَ الْإِنْسَانُ ضَعِيفًا", "İnsan zayıf olarak yaratılmıştır.", "Nisa Suresi, 28"),
        DailyVerse("مَا وَدَّعَكَ رَبُّكَ وَمَا قَلَى", "Rabbin seni terk etmedi ve sana darılmadı.", "Duha Suresi, 3"),
        DailyVerse("وَلَسَوْفَ يُعْطِيكَ رَبُّكَ فَتَرْضَى", "Rabbin sana verecek ve sen de razı olacaksın.", "Duha Suresi, 5"),
        DailyVerse("إِنَّ رَبِّي لَسَمِيعُ الدُّعَاءِ", "Şüphesiz Rabbim duayı hakkıyla işitendir.", "İbrahim Suresi, 39"),
        DailyVerse("وَأَنْ لَيْسَ لِلْإِنْسَانِ إِلَّا مَا سَعَى", "İnsan için ancak çalıştığının karşılığı vardır.", "Necm Suresi, 39"),
        DailyVerse("فَاسْتَقِمْ كَمَا أُمِرْتَ", "Öyleyse emrolunduğun gibi dosdoğru ol.", "Hud Suresi, 112"),
        DailyVerse("إِنَّ اللَّهَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ", "Şüphesiz Allah her şeye kadirdir.", "Bakara Suresi, 20"),
        DailyVerse("وَكَفَى بِاللَّهِ وَكِيلًا", "Vekil olarak Allah yeter.", "Nisa Suresi, 81"),
        DailyVerse("إِنَّ مَعِيَ رَبِّي سَيَهْدِينِ", "Şüphesiz Rabbim benimle beraberdir, bana yol gösterecektir.", "Şuara Suresi, 62")
    )

    private val hadiths = listOf(
        DailyHadith("Ameller niyetlere göredir.", "Buhari, Müslim"),
        DailyHadith("Komşusu açken tok yatan bizden değildir.", "Hâkim"),
        DailyHadith("Sizin en hayırlınız, Kur'an'ı öğrenen ve öğreteninizdir.", "Buhari"),
        DailyHadith("Temizlik imanın yarısıdır.", "Müslim"),
        DailyHadith("Müslüman, elinden ve dilinden diğer Müslümanların emin olduğu kimsedir.", "Buhari, Müslim"),
        DailyHadith("Kolaylaştırınız, zorlaştırmayınız; müjdeleyiniz, nefret ettirmeyiniz.", "Buhari"),
        DailyHadith("Dua, ibadetin özüdür.", "Tirmizi"),
        DailyHadith("Hayra vesile olan, hayrı yapan gibidir.", "Tirmizi"),
        DailyHadith("İman, yetmiş küsur şubedir. En üstünü 'La ilahe illallah' demektir.", "Müslim"),
        DailyHadith("Birbirinize hediye verin ki, aranızdaki sevgi artsın.", "Beyhaki"),
        DailyHadith("Gerçek zenginlik mal çokluğu değil, gönül zenginliğidir.", "Buhari"),
        DailyHadith("Hiçbiriniz kendisi için istediğini kardeşi için de istemedikçe iman etmiş olmaz.", "Buhari"),
        DailyHadith("Müslüman Müslümanın kardeşidir. Ona zulmetmez, onu yardımsız bırakmaz.", "Müslim"),
        DailyHadith("Gülümsemen, kardeşin için bir sadakadır.", "Tirmizi"),
        DailyHadith("Nerede olursan ol, Allah'tan kork.", "Tirmizi"),
        DailyHadith("Kötülüğün peşinden hemen bir iyilik yap ki onu silsin.", "Tirmizi"),
        DailyHadith("En faziletli zikir 'La ilahe illallah'tır.", "Tirmizi"),
        DailyHadith("Utanmıyorsan dilediğini yap.", "Buhari"),
        DailyHadith("Yemeğin bereketi, yemekten önce ve sonra elleri yıkamaktır.", "Ebu Davud"),
        DailyHadith("İnsanlara merhamet etmeyene Allah da merhamet etmez.", "Müslim"),
        DailyHadith("Söz taşıyanlar cennete giremez.", "Buhari"),
        DailyHadith("Bizi aldatan bizden değildir.", "Müslim"),
        DailyHadith("Allah katında amellerin en sevimlisi az da olsa devamlı olanıdır.", "Buhari"),
        DailyHadith("İki nimet vardır ki insanların çoğu bunda aldanmıştır: Sağlık ve boş vakit.", "Buhari"),
        DailyHadith("Güzel söz sadakadır.", "Müslim"),
        DailyHadith("Güneşin doğduğu en hayırlı gün Cuma günüdür.", "Müslim"),
        DailyHadith("Allah güzelliği sever, O güzeldir.", "Müslim"),
        DailyHadith("Sabır, ilk sarsıntı anında olanıdır.", "Buhari"),
        DailyHadith("Allah sizin dış görünüşünüze değil, kalplerinize bakar.", "Müslim"),
        DailyHadith("İnsanların Allah'a en yakın olanı, selamı ilk verendir.", "Ebu Davud")
    )

    private val duas = listOf(
        DailyDua("Allah'ım! Bize dünyada iyilik, ahirette de iyilik ver.", "Bakara, 201"),
        DailyDua("Rabbim! Göğsümü genişlet, işimi kolaylaştır.", "Taha, 25-26"),
        DailyDua("Allah'ım! Faydasız ilimden Sana sığınırım.", "Hadis"),
        DailyDua("Allah'ım! Kalbimi dinin üzere sabit kıl.", "Hadis"),
        DailyDua("Allah'ım! Beni bağışla ve bana merhamet et.", "Hadis"),
        DailyDua("Rabbim! Beni ve neslimi namaz kılanlardan eyle.", "İbrahim, 40"),
        DailyDua("Rabbim! İlmimi artır.", "Taha, 114"),
        DailyDua("Rabbim! Şeytanların vesveselerinden Sana sığınırım.", "Mü'minun, 97"),
        DailyDua("Ey Rabbimiz! Üzerimize sabır yağdır ve canımızı Müslüman olarak al.", "A'raf, 126"),
        DailyDua("Allah'ım! Hidayet verdikten sonra kalplerimizi saptırma.", "Al-i İmran, 8"),
        DailyDua("Allah'ım! Sen affedicisin, affı seversin, beni affet.", "Hadis"),
        DailyDua("Allah'ım! Cehennem azabından Sana sığınırım.", "Hadis"),
        DailyDua("Allah'ım! Tembellikten ve yaşlılıktan Sana sığınırım.", "Hadis"),
        DailyDua("Allah'ım! Senden hidayet, takva ve iffet dilerim.", "Hadis"),
        DailyDua("Allah'ım! Günahlarımı kar ve soğuk su ile temizle.", "Hadis"),
        DailyDua("Allah'ım! Acizlikten ve kederden Sana sığınırım.", "Hadis"),
        DailyDua("Allah'ım! Nefsime takvasını ver ve onu temizle.", "Hadis"),
        DailyDua("Allah'ım! Ürpermeyen kalpten ve doymayan nefisten Sana sığınırım.", "Hadis"),
        DailyDua("Rabbim! Bana katından tertemiz bir soy armağan et.", "Al-i İmran, 38"),
        DailyDua("Rabbim! Beni tek başıma bırakma, Sen varislerin en hayırlısısın.", "Enbiya, 89"),
        DailyDua("Allah'ım! Helal rızık nasip eyle.", "Hadis"),
        DailyDua("Rabbimiz! Bizi Sana teslim olmuş kimseler kıl.", "Bakara, 128"),
        DailyDua("Allah'ım! Beni rızkınla kanaatkar kıl.", "Hadis"),
        DailyDua("Allah'ım! Yaratılışımı güzel kıldığın gibi ahlakımı da güzelleştir.", "Hadis"),
        DailyDua("Rabbim! Hataen işlediklerimizden dolayı bizi sorguya çekme.", "Bakara, 286"),
        DailyDua("Rabbim! Gücümüzün yetmeyeceği yükleri bize yükleme.", "Bakara, 286"),
        DailyDua("Allah'ım! Senden hayırlı olanı dilerim.", "Hadis"),
        DailyDua("Rabbim! Senden merhamet diliyorum.", "Hadis"),
        DailyDua("Allah'ım! Senden sevgini ve Seni sevenlerin sevgisini dilerim.", "Hadis"),
        DailyDua("Rabbimiz! Bize katından bir rahmet ver.", "Kehf, 10")
    )

    private val advices = listOf(
        DailyAdvice("Güne 'Bismillah' ile başlayarak bereketi hayatına davet et."),
        DailyAdvice("Her gün en az bir kişiye gülümse; bu senin için bir sadakadır."),
        DailyAdvice("Namazlarını vaktinde kılmaya özen göster, ruhun huzur bulsun."),
        DailyAdvice("Anne ve babanın rızasını al; Allah'ın rızası onlardadır."),
        DailyAdvice("Gıybetten ve boş sözden uzak durarak dilini temiz tut."),
        DailyAdvice("Sabah ve akşam zikirlerini ihmal etme, manevi kalkanındır."),
        DailyAdvice("Her gece uyumadan önce günün muhasebesini yap."),
        DailyAdvice("Hangi işi yaparsan yap, en iyisini ve en güzelini yapmaya çalış."),
        DailyAdvice("Öfkelendiğinde susmayı veya abdest almayı dene."),
        DailyAdvice("Küçük de olsa her gün bir miktar sadaka vermeye çalış."),
        DailyAdvice("Kur'an-ı Kerim'den her gün en az bir sayfa oku ve anlamını düşün."),
        DailyAdvice("Başkalarının hatalarını ört ki, Allah da senin hatalarını örtsün."),
        DailyAdvice("Tevekkül et; her şeyin dizgini Allah'ın elindedir."),
        DailyAdvice("Kibirli olma, tevazu her zaman kazandırır."),
        DailyAdvice("İnsanlara karşı dürüst ol, güvenilir bir Müslüman olmanın temelidir."),
        DailyAdvice("Zamanını boşa harcama, her anın kıymetini bil."),
        DailyAdvice("Allah'ı çok an ki, O da seni ansın."),
        DailyAdvice("Cömert ol, paylaştıkça bereketin arttığını göreceksin."),
        DailyAdvice("Kin tutma, affetmek en büyük erdemdir."),
        DailyAdvice("Yemekten önce ve sonra ellerini yıka, sünnete uy."),
        DailyAdvice("İlim öğrenmeye çalış, beşikten mezara kadar talebe ol."),
        DailyAdvice("Çevrendeki yaşlıları ziyaret et, dualarını al."),
        DailyAdvice("Hayvanlara karşı merhametli ol, onlar Allah'ın dilsiz kullarıdır."),
        DailyAdvice("Doğayı koru, her ağaç ve bitki birer zikirdir."),
        DailyAdvice("Söz verdiğinde sözünde dur, mümin emanete hıyanet etmez."),
        DailyAdvice("Misafire ikram et, bereketiyle gelir."),
        DailyAdvice("Giyiminde ve davranışlarında aşırılıktan kaçın, dengeli ol."),
        DailyAdvice("İstişare et, danışan dağları aşar."),
        DailyAdvice("Daima 'Elhamdülillah' de, şükür nimeti artırır."),
        DailyAdvice("Ölümü unutma, dünya hayatının geçici olduğunu hatırla.")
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

    fun getDailyAdvice(): DailyAdvice {
        val index = getDayOfYearHash() % advices.size
        return advices[index]
    }

    private fun getDayOfYearHash(): Int {
        val calendar = Calendar.getInstance()
        return calendar.get(Calendar.DAY_OF_YEAR) + calendar.get(Calendar.YEAR)
    }
}
