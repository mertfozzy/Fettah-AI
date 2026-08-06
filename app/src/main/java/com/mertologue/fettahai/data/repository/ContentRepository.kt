package com.mertologue.fettahai.data.repository

import com.mertologue.fettahai.data.model.DuaItem
import com.mertologue.fettahai.data.model.Surah
import com.mertologue.fettahai.tools.Mosque
import com.mertologue.fettahai.tools.QuizQuestion
import com.google.android.gms.maps.model.LatLng
import com.mertologue.fettahai.ui.drawer.ReligiousDay

object ContentRepository {

    val religiousDays = listOf(
        ReligiousDay("Regaip Kandili", "12 Ocak 2026"),
        ReligiousDay("Miraç Kandili", "6 Şubat 2026"),
        ReligiousDay("Berat Kandili", "24 Şubat 2026"),
        ReligiousDay("Ramazan Başlangıcı", "11 Mart 2026"),
        ReligiousDay("Kadir Gecesi", "5 Nisan 2026"),
        ReligiousDay("Ramazan Bayramı", "10-12 Nisan 2026"),
        ReligiousDay("Kurban Bayramı", "16-19 Haziran 2026"),
        ReligiousDay("Hicri Yılbaşı", "7 Temmuz 2026"),
        ReligiousDay("Aşure Günü", "16 Temmuz 2026"),
        ReligiousDay("Mevlid Kandili", "15 Eylül 2026")
    )

    val mosques = listOf(
        Mosque("Sultan Ahmet Camii", LatLng(41.0054, 28.9768), "2.1km"),
        Mosque("Süleymaniye Camii", LatLng(41.0161, 28.9639), "3.4km"),
        Mosque("Eyüp Sultan Camii", LatLng(41.0478, 28.9341), "5.8km"),
        Mosque("Fatih Camii", LatLng(41.0198, 28.9498), "4.2km"),
        Mosque("Ortaköy Camii", LatLng(41.0473, 29.0270), "7.1km")
    )

    val quizQuestions = listOf(
        QuizQuestion(
            "İslam'ın beş şartından hangisi mali bir yükümlülüktür?",
            listOf("Namaz", "Oruç", "Zekat", "Hac"),
            2,
            "Zekat, dinen zengin sayılan Müslümanların mallarının belli bir kısmını fakirlere vermesidir."
        ),
        QuizQuestion(
            "Kur'an-ı Kerim'in ilk inen ayeti hangisidir?",
            listOf("Fatiha", "İhlas", "Alak 1-5", "Bakara 1"),
            2,
            "Alak suresinin ilk 5 ayeti, Peygamber Efendimize Cebrail (a.s) vasıtasıyla Hira mağarasında indirilmiştir."
        ),
        QuizQuestion(
            "Peygamber Efendimizin (s.a.v) doğduğu şehir hangisidir?",
            listOf("Medine", "Kudüs", "Mekke", "Taif"),
            2,
            "Peygamberimiz Hz. Muhammed (s.a.v) 571 yılında Mekke'de dünyaya gelmiştir."
        )
    )

    val surahs = listOf(
        Surah(1, "Al-Fatihah", "Fatiha", "الفاتحة", 7, "Mekkî", "بِسْمِ اللَّهِ الرَّحْمَنِ الرَّحِيمِ (1) الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ (2) الرَّحْمَنِ الرَّحِيمِ (3) مَالِكِ يَوْمِ الدِّينِ (4) إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ (5) اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ (6) صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ (7)", "Rahman ve Rahim olan Allah'ın adıyla. Hamd, Alemlerin Rabbi Allah'a mahsustur. O, Rahman ve Rahimdir. Hesap gününün sahibidir. Yalnız Sana ibadet eder ve yalnız Senden yardım dileriz. Bizi doğru yola ilet; kendilerine nimet verdiklerinin yoluna. Gazaba uğrayanların ve sapmışların yoluna değil."),
        Surah(2, "Al-Baqarah (Son 2 Ayet)", "Bakara (Amenerrasulu)", "البقرة", 286, "Medenî", "آمَنَ الرَّسُولُ بِمَا أُنْزِلَ إِلَيْهِ مِنْ رَبِّهِ وَالْمُؤْمِنُونَ ۚ كُلٌّ آمَنَ بِاللَّهِ وَمَلَائِكَتِهِ وَكُتُبِهِ وَرُسُلِهِ لَا نُفَرِّقُ بَيْنَ أَحَدٍ مِنْ رُسُلِهِ ۚ وَقَالُوا سَمِعْنَا وَأَطَعْنَا ۖ غُفْرَانَكَ رَبَّنَا وَإِلَيْكَ الْمَصِيرُ...", "Peygamber, Rabbinden kendisine indirilene iman etti, müminler de (iman ettiler). Her biri; Allah'a, meleklerine, kitaplarına ve peygamberlerine iman ettiler ve şöyle dediler: 'Onun peygamberlerinden hiçbirini (diğerinden) ayırt etmeyiz.' Şöyle de dediler: 'İşittik ve itaat ettik. Ey Rabbimiz! Bağışlamanı dileriz. Dönüş sanadır.'"),
        Surah(18, "Al-Kahf", "Kehf", "الكهف", 110, "Mekkî", "الْحَمْدُ لِلَّهِ الَّذِي أَنْزَلَ عَلَىٰ عَبْدِهِ الْكِتَابَ وَلَمْ يَجْعَلْ لَهُ عِوَجًا...", "Hamd, kuluna Kitab'ı indiren ve onda hiçbir eğrilik yapmayan Allah'a mahsustur."),
        Surah(36, "Ya-Sin", "Yasin", "يس", 83, "Mekkî", "يس (1) وَالْقُرْآنِ الْحَكِيمِ (2) إِنَّكَ لَمِنَ الْمُرْسَلِينَ (3) عَلَى صِرَاطٍ مُسْتَقِيمٍ (4) تَنْزِيلَ الْعَزِيزِ الرَّحِيمِ (5)...", "Yasin. Hikmet dolu Kur'an'a andolsun ki, sen elbette gönderilen peygamberlerdensin. Dosdoğru bir yol üzerindesin. (Bu Kur'an) üstün ve çok merhametli olan Allah tarafından indirilmiştir."),
        Surah(55, "Ar-Rahman", "Rahman", "الرحمن", 78, "Medenî", "الرَّحْمَنُ (1) عَلَّمَ الْقُرْآنَ (2) خَلَقَ الْإِنْسَانَ (3) عَلَّمَهُ الْبَيَانَ (4)...", "Rahman, Kur'an'ı öğretti. İnsanı yarattı. Ona beyanı (düşünüp ifade etmeyi) öğretti."),
        Surah(56, "Al-Waqi'ah", "Vakıa", "الواقعة", 96, "Mekkî", "إِذَا وَقَعَتِ الْوَاقِعَةُ (1) لَيْسَ لِوَقْعَتِهَا كَاذِبَةٌ (2)...", "O müthiş olay (kıyamet) koptuğu zaman, onun kopuşunu yalanlayacak kimse yoktur."),
        Surah(67, "Al-Mulk", "Mülk (Tebareke)", "الملك", 30, "Mekkî", "تَبَارَكَ الَّذِي بِيَدِهِ الْمُلْكُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ (1)...", "Mutlak hükümranlık elinde olan Allah, yüceler yücesidir ve O her şeye kadirdir."),
        Surah(78, "An-Naba", "Nebe (Amme)", "النبأ", 40, "Mekkî", "عَمَّ يَتَسَاءَلُونَ (1) عَنِ النَّبَإِ الْعَظِيمِ (2)...", "Birbirlerine neyi sorup duruyorlar? O büyük haberi mi?"),
        Surah(93, "Ad-Duha", "Duha", "الضحى", 11, "Mekkî", "وَالضُّحَىٰ (1) وَاللَّيْلِ إِذَا سَجَىٰ (2) مَا وَدَّعَكَ رَبُّكَ وَمَا قَلَىٰ (3)...", "Kuşluk vaktine andolsun. Karanlığı çöktüğü zaman geceye andolsun ki, Rabbin seni terk etmedi ve sana darılmadı."),
        Surah(94, "Ash-Sharh", "İnşirah", "الشرح", 8, "Mekkî", "أَلَمْ نَشْرَحْ لَكَ صَدْرَكَ (1) وَوَضَعْنَا عَنْكَ وِزْرَكَ (2) الَّذِي أَنْقَضَ ظَهْرَكَ (3)...", "Senin göğsünü açıp genişletmedik mi? Belini büken yükünü üzerinden kaldırmadık mı?"),
        Surah(95, "At-Tin", "Tin", "التين", 8, "Mekkî", "وَالتِّينِ وَالزَّيْتُونِ (1) وَطُورِ سِينِينَ (2) وَهَٰذَا الْبَلَدِ الْأَمِينِ (3)...", "İncire ve zeytine andolsun. Sina dağına andolsun. Bu güvenli şehre (Mekke'ye) andolsun."),
        Surah(96, "Al-'Alaq", "Alak", "العلق", 19, "Mekkî", "اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ (1) خَلَقَ الْإِنْسَانَ مِنْ عَلَقٍ (2)...", "Yaratan Rabbinin adıyla oku! O, insanı bir alak'tan yarattı."),
        Surah(97, "Al-Qadr", "Kadir", "القدر", 5, "Mekkî", "إِنَّا أَنْزَلْنَاهُ فِي لَيْلَةِ الْقَدْرِ (1) وَمَا أَدْرَاكَ مَا لَيْلَةُ الْقَدْرِ (2)...", "Şüphesiz biz onu (Kur'an'ı) Kadir gecesinde indirdik. Kadir gecesinin ne olduğunu sen bilir misin?"),
        Surah(103, "Al-'Asr", "Asr", "العصر", 3, "Mekkî", "وَالْعَصْرِ (1) إِنَّ الْإِنْسَانَ لَفِي خُسْرٍ (2) إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ...", "Zamana andolsun ki, insan gerçekten ziyan içindedir. Ancak iman edip salih ameller işleyenler..."),
        Surah(105, "Al-Fil", "Fil", "الفيل", 5, "Mekkî", "أَلَمْ تَرَ كَيْفَ فَعَلَ رَبُّكَ بِأَصْحَابِ الْفِيلِ (1)...", "Rabbinin fil sahiplerine ne yaptığını görmedin mi?"),
        Surah(106, "Quraysh", "Kureyş", "قريش", 4, "Mekkî", "لِإِيلَافِ قُرَيْشٍ (1) إِيلَافِهِمْ رِحْلَةَ الشِّتَاءِ وَالصَّيْفِ (2)...", "Kureyş'i alıştırdığı için; onları kış ve yaz yolculuklarına alıştırdığı için..."),
        Surah(107, "Al-Ma'un", "Maun", "الماعون", 7, "Mekkî", "أَرَأَيْتَ الَّذِي يُكَذِّبُ بِالدِّينِ (1) فَذَٰلِكَ الَّذِي يَدُعُّ الْيَتِيمَ (2)...", "Dini yalanlayanı gördün mü? İşte o, yetimi itip kakar."),
        Surah(108, "Al-Kawthar", "Kevser", "الكوثر", 3, "Mekkî", "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ (1) فَصَلِّ لِرَبِّكَ وَانْحَرْ (2) إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ (3)", "Şüphesiz biz sana Kevser'i verdik. Öyleyse Rabbin için namaz kıl ve kurban kes. Asıl sonu kesik olan, sana buğzedendir."),
        Surah(109, "Al-Kafirun", "Kafirun", "الكافرون", 6, "Mekkî", "قُلْ يَا أَيُّهَا الْكَافِرُونَ (1) لَا أَعْبُدُ مَا تَعْبُدُونَ (2)...", "De ki: 'Ey kafirler! Ben sizin taptıklarınıza tapmam.'"),
        Surah(110, "An-Nasr", "Nasr", "النصر", 3, "Medenî", "إِذَا جَاءَ نَصْرُ اللَّهِ وَالْفَتْحُ (1) وَرَأَيْتَ النَّاسَ يَدْخُلُونَ فِي دِينِ اللَّهِ أَفْوَاجًا...", "Allah'ın yardımı ve fetih geldiği zaman ve insanların dalga dalga Allah'ın dinine girdiğini gördüğünde..."),
        Surah(111, "Al-Masad", "Tebbet", "المسد", 5, "Mekkî", "تَبَّتْ يَدَا أَبِي لَهَبٍ وَتَبَّ (1) مَا أَغْنَىٰ عَنْهُ مَالُهُ وَمَا كَسَبَ (2)...", "Ebu Leheb'in elleri kurusun, kurudu da! Ne malı ne de kazandığı ona fayda vermedi."),
        Surah(112, "Al-Ikhlas", "İhlas", "الإخلاص", 4, "Mekkî", "قُلْ هُوَ اللَّهُ أَحَدٌ (1) اللَّهُ الصَّمَدُ (2) لَمْ يَلِدْ وَلَمْ يُولَدْ (3) وَلَمْ يَكُنْ لَهُ كُفُوًا أَحَدٌ (4)", "De ki: O, Allah'tır, tektir. Allah Samed'dir. O, doğurmamış ve doğurulmamıştır. Onun hiçbir dengi yoktur."),
        Surah(113, "Al-Falaq", "Felak", "الفلق", 5, "Mekkî", "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ (1) مِنْ شَرِّ مَا خَلَقَ (2) وَمِنْ شَرِّ غَاسِقٍ إِذَا وَقَبَ (3) وَمِنْ شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ (4) وَمِنْ شَرِّ حَاسِدٍ إِذَا حَسَدَ (5)", "De ki: Sabahın Rabbine sığınırım; yarattığı şeylerin şerrinden, karanlığı çöktüğü zaman gecenin şerrinden, düğümlere üfleyen büyücülerin şerrinden ve haset ettiği vakit hasetçinin şerrinden."),
        Surah(114, "An-Nas", "Nas", "الناس", 6, "Mekkî", "قُلْ أَعُوذُ بِرَبِّ النَّاسِ (1) مَلِكِ النَّاسِ (2) إِلَهِ النَّاسِ (3) مِنْ شَرِّ الْوَسْوَاسِ الْخَنَّاسِ (4) الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ (5) مِنَ الْجِنَّةِ وَالنَّاسِ (6)", "De ki: İnsanların Rabbine sığınırım; insanların malikine, insanların ilahına; o sinsi vesvesecinin şerrinden ki, insanların göğüslerine vesvese verir; gerek cinlerden, gerekse insanlardan.")
    )

    val dailyDuas = listOf(
        DuaItem("Sabah Zikri", "Günlük", "اللّهُـمَّ بِكَ أَصْـبَحْنا وَبِكَ أَمْسَـينا", "Allahümme bike asbahna ve bike emseyna", "Allah'ım, Senin yardımınla sabaha erdik ve Senin yardımınla akşama erdik."),
        DuaItem("Uyumadan Önce", "Günlük", "بِاسْمِكَ اللّهُمَّ أَمُوتُ وَأَحْيَا", "Bismikellahümme emütü ve ahya", "Senin adınla ey Allah'ım, ölür ve dirilirim (uyur ve uyanırım)."),
        DuaItem("Uyanınca", "Günlük", "الْحَمْدُ للهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ", "Elhamdü lillahillezi ahyana ba'de ma ematena ve ileyhin-nuşür", "Bizi öldürdükten sonra dirilten Allah'a hamdolsun. Dönüş ancak O'nadır."),
        DuaItem("Eve Girerken", "Günlük", "اللَّهُمَّ إِنِّي أَسْأَلُكَ خَيْرَ الْمَوْلِجِ وَخَيْرَ الْمَخْرَجِ", "Allahümme inni es'elüke hayral mevleci ve hayral mahrec", "Allah'ım! Senden hayırlı giriş ve hayırlı çıkış dilerim."),
        DuaItem("Evden Çıkarken", "Günlük", "بِسْمِ اللهِ تَوَكَّلْتُ عَلَى اللهِ", "Bismillahi tevekkeltü alellah", "Allah'ın adıyla, Allah'a tevekkül ettim."),
        DuaItem("Yemekten Sonra", "Günlük", "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ", "Elhamdü lillahillezi at'amena ve sekana ve cealena müslimin", "Bizi doyuran, susuzluğumuzu gideren ve bizi Müslüman kılan Allah'a hamdolsun."),
        DuaItem("Aynaya Bakarken", "Günlük", "اللَّهُمَّ كَمَا حَسَّنْتَ خَلْقِي فَحَسِّنْ خُلُقِي", "Allahümme kema hassente halki fe hassin huluki", "Allah'ım! Yaratılışımı güzel kıldığın gibi ahlakımı da güzelleştir."),
        DuaItem("Giyinirken", "Günlük", "الْحَمْدُ لِلَّهِ الَّذِي كَسَانِي هَذَا الثَّوْبَ", "Elhamdü lillahillezi kesani haze's-sevbe", "Bana bu elbiseyi giydiren Allah'a hamdolsun."),
        DuaItem("Abdestten Sonra", "Günlük", "أَشْهَدُ أَنْ لاَ إِلَهَ إِلاَّ اللَّهُ وَحْدَهُ لاَ شَرِيكَ لَهُ", "Eşhedü en la ilahe illallahu vahdehu la şerike leh", "Allah'tan başka ilah olmadığına, O'nun tek olduğuna şehadet ederim.")
    )

    val prayerDuas = listOf(
        DuaItem("Camiye Girerken", "Namaz", "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ", "Allahümme-ftah lî ebvabe rahmetik", "Allah'ım, bana rahmet kapılarını aç."),
        DuaItem("Camiden Çıkarken", "Namaz", "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ", "Allahümme innî es'elüke min fadlik", "Allah'ım, Senin lütfundan isterim."),
        DuaItem("Ezan Duası", "Namaz", "اللَّهُمَّ رَبَّ هَذِهِ الدَّعْوَةِ التَّامَّةِ", "Allahümme Rabbe hazihi'd-da'veti't-tammeh", "Ey bu tam davetin ve kılınacak namazın Rabbi olan Allah'ım!"),
        DuaItem("Namazdan Sonra (1)", "Namaz", "اللَّهُمَّ أَنْتَ السَّلاَمُ وَمِنْكَ السَّلاَمُ", "Allahümme ente's-selamü ve minke's-selam", "Allah'ım! Sen selam ve esenlik verensin, selam ve esenlik Sendendir."),
        DuaItem("Namazdan Sonra (2)", "Namaz", "اللَّهُمَّ أَعِنِّي عَلَى ذِكْرِكَ وَشُكْرِكَ", "Allahümme einni ala zikrike ve şükrike", "Allah'ım! Seni anmak, Sana şükretmek için bana yardım et."),
        DuaItem("Teşehhüdde Dua", "Namaz", "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً", "Rabbena atina fiddünya haseneten", "Rabbimiz! Bize dünyada da iyilik ver."),
        DuaItem("İstihare Duası", "Namaz", "اللَّهُمَّ إِنِّي أَسْتَخِيرُكَ بِعِلْمِكَ", "Allahümme inni estehiruke bi-ilmike", "Allah'ım! İlminle Senden hayır diliyorum.")
    )

    val healingDuas = listOf(
        DuaItem("Genel Şifa", "Şifa", "أذْهِبِ الْبَأْسَ رَبَّ النَّاسِ وَاشْفِ أَنْتَ الشَّافِي", "Ezhibil-be'se Rabben-nâsi veşfi enteş-Şâfî", "Ey insanların Rabbi! Acıyı gider, şifa ver, Şafi olan ancak Sensin."),
        DuaItem("Ağrı İçin", "Şifa", "أَعُوذُ بِعِزَّةِ اللَّهِ وَقُدْرَتِهِ مِنْ شَرِّ مَا أَجِدُ", "Eüzü bi-izzetillahi ve kudretihi min şerri ma ecidü", "Hissettiğim acının şerrinden Allah'ın izzetine ve kudretine sığınırım."),
        DuaItem("Hastayı Ziyaret Ederken", "Şifa", "لاَ بَأْسَ طَهُورٌ إِنْ شَاءَ اللَّهُ", "La be'se tahurun inşaallah", "Zararı yok, inşallah günahlarından arınmana vesile olur."),
        DuaItem("Göz Değmesine Karşı", "Şifa", "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّةِ", "Eüzü bi kelimatillahi't-tammeti", "Allah'ın tam kelimelerine sığınırım.")
    )
    
    val hardTimeDuas = listOf(
        DuaItem("Sıkıntı Anında", "Sıkıntı", "لاَ إِلَهَ إِلاَّ أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ", "La ilahe illa ente sübhaneke inni küntü minez-zalimin", "Senden başka ilah yoktur. Seni eksikliklerden tenzih ederim. Ben zalimlerden oldum."),
        DuaItem("Keder ve Üzüntüde", "Sıkıntı", "يَا حَيُّ يَا قَيُّومُ بِرَحْمَتِكَ أَسْتَغِيثُ", "Ya Hayyü ya Kayyüm bi-rahmetike esteğisü", "Ey Hayy ve Kayyüm olan Allah'ım! Rahmetinle yardım dilerim."),
        DuaItem("Borçtan Kurtulmak İçin", "Sıkıntı", "اللَّهُمَّ اكْفِنِي بِحَلالِكَ عَنْ حَرَامِكَ", "Allahümmekfini bi-halalike an haramike", "Allah'ım! Helal rızkınla beni haramdan koru."),
        DuaItem("Zor Bir İşle Karşılaşınca", "Sıkıntı", "اللَّهُمَّ لاَ سَهْلَ إِلاَّ مَا جَعَلْتَهُ سَهْلاً", "Allahümme la sehle illa ma cealtehü sehlen", "Allah'ım! Senin kolaylaştırdığından başka kolay yoktur."),
        DailyDua("Rabbim! Göğsümü genişlet, işimi kolaylaştır.", "Sıkıntı").let { DuaItem(it.reference, "Sıkıntı", "رَبِّ اشْرَحْ لِي صَدْرِي وَيَسِّرْ لِي أَمْرِي", "Rabbişrahli sadri ve yessirli emri", it.text) }
    )
    
    val gratitudeDuas = listOf(
        DuaItem("Şükür Duası", "Şükür", "الْحَمْدُ لِلَّهِ حَمْدًا كَثِيرًا طَيِّبًا مُبَارَكًا فِيهِ", "Elhamdü lillahi hamden kesiran tayyiben mübareken fih", "Allah'a çokça, tertemiz ve mübarek hamd ile hamdolsun."),
        DuaItem("Nimet İçin", "Şükür", "مَا شَاءَ اللَّهُ لاَ قُوَّةَ إِلاَّ بِاللَّهِ", "Maşaallah la kuvvete illa billah", "Allah ne dilerse o olur, kuvvet ancak Allah'ındır."),
        DuaItem("Huzur İçin", "Şükür", "حَسْبُنَا اللَّهُ وَنِعْمَ الْوَكِيلُ", "Hasbünallahu ve ni'mel vekil", "Allah bize yeter, O ne güzel vekildir.")
    )
}
