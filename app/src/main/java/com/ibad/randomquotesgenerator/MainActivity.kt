package com.ibad.randomquotesgenerator

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ibad.randomquotesgenerator.ui.theme.RandomQuotesGeneratorTheme

import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RandomQuotesGeneratorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuoteGeneratorApp()
                }
            }
        }
    }
}

@Composable
fun QuoteGeneratorApp() {
    val context = LocalContext.current

    // Daftar kutipan dan penulis (TOTAL 50 KUTIPAN)
    val quoteData = remember {
        listOf(
            Pair("مَنْ جَدَّ وَجَدَ  Siapa yang bersungguh-sungguh, dia akan berhasil.", "no1"),
            Pair("مَنْ صَبَرَ ظَفِرَ  Siapa yang bersabar, dia akan beruntung.", "no2"),
            Pair("اَلْعَقْلُ السَّلِيْمُ فِي الْجِسْمِ السَّلِيْمِ  Akal yang sehat itu terletak pada badan yang sehat.", "no3"),
            Pair("اَلْعِلْمُ بِلاَ عَمَلٍ كَالشَّجَرِ بِلاَ ثَمَرٍ  Ilmu tanpa amal bagaikan pohon tak berbuah.", "no4"),
            Pair("إِذَا تَمَّ الْعَقْلُ قَلَّ الْكَلاَمُ  Apabila akal telah sempurna, sedikitlah bicara.", "no5"),
            Pair("اَلإتِّحَادُ أَسَاسُ النَّجَاحِ  Persatuan adalah dasar keberhasilan.", "no6"),
            Pair("النَّظَافَةُ مِنَ الإِيْمَانِ  Kebersihan adalah sebagian dari iman.", "no7"),
            Pair("طَلَبُ الْعِلْمِ فَرِيْضَةٌ عَلَى كُلِّ مُسْلِمٍ وَمُسْلِمَةٍ  Menuntut ilmu itu wajib bagi setiap muslim laki-laki dan perempuan.", "no8"),
            Pair("مَنْ يَزْرَعْ يَحْصُدْ  Siapa yang menanam, dia akan menuai.", "no9"),
            Pair("لَوْلاَ الأَمَلُ لَخَرِبَ الْعَالَمُ  Kalau bukan karena harapan, niscaya dunia akan hancur.", "no10"),
            Pair("قُلِ الْحَقَّ وَلَوْ كَانَ مُرًّا  Katakanlah yang benar meskipun pahit.", "no11"),
            Pair("خَيْرُ جَلِيْسٍ فِي الزَّمَانِ كِتَابٌ  Sebaik-baik teman duduk sepanjang masa adalah buku.", "no12"),
            Pair("لاَ تَجْلِسْ إِلاَّ مَعَ مَنْ يُذَكِّرُكَ بِاللهِ  Janganlah kamu duduk kecuali dengan orang yang mengingatkanmu kepada Allah.", "no13"),
            Pair("الدَّوَاءُ قَبْلَ التَّوَقِّي  Pencegahan lebih baik daripada pengobatan.", "no14"),
            Pair("آفَةُ الْعِلْمِ النِّسْيَانُ  Bencana ilmu adalah lupa.", "no15"),
            Pair("لاَ حَسَدَ إِلاَّ فِي اثْنَيْنِ  Tidak ada iri hati kecuali dalam dua hal.", "no16"),
            Pair("الصَّبْرُ يُعِيْنُ عَلَى كُلِّ أَمْرٍ  Kesabaran membantu dalam setiap urusan.", "no17"),
            Pair("مَنْ عَرَفَ بُعْدَ السَّفَرِ اسْتَعَدَّ  Siapa yang mengetahui jauhnya perjalanan, dia akan bersiap-siap.", "no18"),
            Pair("الْوَقْتُ كَالسَّيْفِ إِنْ لَمْ تَقْطَعْهُ قَطَعَكَ  Waktu itu seperti pedang, jika kamu tidak memotongnya, dia akan memotongmu.", "no19"),
            Pair("الصَّبْرُ مِفْتَاحُ الْفَرَجِ  Kesabaran adalah kunci kelapangan.", "no20"),
            Pair("مَنْ سَارَ عَلَى الدَّرْبِ وَصَلَ  Siapa yang berjalan di atas jalannya, dia akan sampai.", "no21"),
            Pair("فَكِّرْ قَبْلَ أَنْ تَتَحَدَّثَ  Berpikirlah sebelum berbicara.", "no22"),
            Pair("رُبَّمَا تَكُوْنُ الشِّدَّةُ مِحْرَابًا لِلْفَرَجِ  Terkadang kesulitan adalah tanda datangnya kemudahan.", "no23"),
            Pair("الْحَيَاةُ كِفَاحٌ  Hidup adalah perjuangan.", "no24"),
            Pair("الدُّنْيَا مَزْرَعَةُ الآخِرَةِ  Dunia adalah ladang akhirat.", "no25"),
            Pair("إِنَّمَا الأَعْمَالُ بِالنِّيَّاتِ  Sesungguhnya setiap amal itu tergantung niatnya.", "no26"),
            Pair("مَنْ حَفَرَ حُفْرَةً لأَخِيْهِ وَقَعَ فِيْهَا  Siapa yang menggali lubang untuk saudaranya, dia akan jatuh ke dalamnya.", "no27"),
            Pair("الْجَنَّةُ تَحْتَ أَقْدَامِ الأُمَّهَاتِ  Surga itu di bawah telapak kaki ibu.", "no28"),
            Pair("إِذَا لَمْ تَكُنْ رَأْسًا فَكُنْ ذَنَبًا جَيِّدًا  Jika kamu tidak bisa menjadi kepala, jadilah ekor yang baik.", "no29"),
            Pair("الْحَرَكَةُ بَرَكَةٌ  Gerakan itu berkah.", "no30"),
            Pair("لاَ تَحْقِرَنَّ أَحَدًا فَكُلُّ شَيْءٍ لَهُ قِيْمَةٌ  Janganlah meremehkan siapapun, karena setiap sesuatu memiliki nilai.", "no31"),
            Pair("الْفَقْرُ لَيْسَ عَيْبًا  Kefakiran itu bukanlah aib.", "no32"),
            Pair("خَيْرُ النَّاسِ أَنْفَعُهُمْ لِلنَّاسِ  Sebaik-baik manusia adalah yang paling bermanfaat bagi manusia lainnya.", "no33"),
            Pair("الْعِلْمُ نُوْرٌ وَالْجَهْلُ ظُلُمَاتٌ  Ilmu itu cahaya dan kebodohan itu kegelapan.", "no34"),
            Pair("مَنْ كَانَ فِي حَاجَةِ أَخِيْهِ كَانَ اللهُ فِي حَاجَتِهِ  Siapa yang membantu kebutuhan saudaranya, Allah akan membantu kebutuhannya.", "no35"),
            Pair("لَيْسَ كُلُّ مَا يُعْلَمُ يُقَالُ  Tidak semua yang diketahui harus dikatakan.", "no36"),
            Pair("الصِّدْقُ يُنْجِيْكَ  Kejujuran menyelamatkanmu.", "no37"),
            Pair("أَفْضَلُ الأَعْمَالِ أَدْوَمُهَا وَإِنْ قَلَّ  Sebaik-baik amal adalah yang paling rutin, meskipun sedikit.", "no38"),
            Pair("قِلَّةُ الْكَلاَمِ تَدُلُّ عَلَى كَثْرَةِ الْعَقْلِ  Sedikit bicara menunjukkan banyak akal.", "no39"),
            Pair("الإِنْسَانُ عَبِيْدُ الإِحْسَانِ  Manusia adalah hamba kebaikan.", "no40"),
            Pair("التَّعَاوُنُ عَلَى الْبِرِّ وَالتَّقْوَى  Tolong-menolonglah dalam kebaikan dan takwa.", "no41"),
            Pair("إِنَّ مَعَ الْعُسْرِ يُسْرًا  Sesungguhnya bersama kesulitan ada kemudahan.", "no42"),
            Pair("لاَ تَسْأَلْ عَمَّا لَمْ تَعْلَمْ  Jangan bertanya tentang apa yang tidak kamu ketahui.", "no43"),
            Pair("تَعَلَّمُوْا مِنَ النَّصِيْحَةِ  Belajarlah dari nasihat.", "no44"),
            Pair("كَمْ مِنْ كَبِيْرٍ اشْتَهَرَ بِسُوْءِ أَخْلاَقِهِ  Berapa banyak orang besar yang terkenal karena akhlaknya yang buruk.", "no45"),
            Pair("الاِسْتِقَامَةُ خَيْرٌ مِنْ أَلْفِ كَرَامَةٍ  Istiqamah lebih baik dari seribu kemuliaan.", "no46"),
            Pair("مَنْ نَظَرَ فِي عَوَاقِبِ الأُمُوْرِ سَلِمَ مِنَ الْحَذَرِ  Siapa yang melihat akibat dari suatu urusan, dia akan selamat dari bahaya.", "no47"),
            Pair("لَيْسَ الْغِنَى عَنْ كَثْرَةِ الأَعْرَاضِ وَلَكِنَّ الْغِنَى غِنَى النَّفْسِ  Kekayaan itu bukanlah dengan banyaknya harta benda, tetapi kekayaan adalah kekayaan jiwa.", "no48")
        )
    }


    val backgroundColorsList = remember {
        listOf(
            listOf(Color(0xFF8E2DE2), Color(0xFF4A00E0)), // Ungu ke Biru Tua
            listOf(Color(0xFFFC5C7D), Color(0xFF6A82FB)), // Pink ke Biru Cerah
            listOf(Color(0xFFFF9A9E), Color(0xFFFAD0C4)), // Orange Muda ke Peach
            listOf(Color(0xFF8BC34A), Color(0xFF009688)), // Hijau Muda ke Teal
            listOf(Color(0xFFFDC830), Color(0xFFF37335)), // Kuning ke Orange
            listOf(Color(0xFF2193B0), Color(0xFF6DD5ED))  // Biru Langit ke Biru Muda
        )
    }

    var currentQuoteIndex by remember { mutableStateOf(0) }
    var isFavorite by remember { mutableStateOf(false) }
    var currentBackgroundGradient by remember { mutableStateOf(backgroundColorsList[0]) }

    fun updateQuoteAndBackground() {
        val newIndex = Random.nextInt(quoteData.size)
        currentQuoteIndex = newIndex
        isFavorite = false
        currentBackgroundGradient = backgroundColorsList[Random.nextInt(backgroundColorsList.size)]
    }

    val currentQuote = quoteData[currentQuoteIndex].first
    val currentAuthor = "- ${quoteData[currentQuoteIndex].second}"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = currentBackgroundGradient))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Kutipan ${currentQuoteIndex + 1} dari ${quoteData.size}",
            fontSize = 14.sp,
            color = Color.White.copy(alpha = 0.8f),
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            shadowElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        ) {
            Crossfade(
                targetState = currentQuote,
                animationSpec = tween(durationMillis = 500)
            ) { quote ->
                Text(
                    text = quote,
                    modifier = Modifier.padding(24.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 24.sp,
                    fontStyle = FontStyle.Italic,
                    color = Color.Black,
                    lineHeight = 32.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Crossfade(
            targetState = currentAuthor,
            animationSpec = tween(durationMillis = 500)
        ) { author ->
            Text(
                text = author,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val sendIntent: Intent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "$currentQuote\n$currentAuthor")
                type = "text/plain"
            }
            val shareIntent = Intent.createChooser(sendIntent, null)

            IconButton(
                onClick = {
                    context.startActivity(shareIntent)
                    Toast.makeText(context, "Membagikan kutipan...", Toast.LENGTH_SHORT).show()
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.Share,
                    contentDescription = "Bagikan Kutipan",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            IconButton(
                onClick = {
                    val clipboardManager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clipData = ClipData.newPlainText("quote", "$currentQuote\n$currentAuthor")
                    clipboardManager.setPrimaryClip(clipData)
                    Toast.makeText(context, "Kutipan disalin!", Toast.LENGTH_SHORT).show()
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.ContentCopy,
                    contentDescription = "Salin Kutipan",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            IconButton(
                onClick = {
                    isFavorite = !isFavorite
                    val toastMessage = if (isFavorite) "Ditambahkan ke favorit!" else "Dihapus dari favorit!"
                    Toast.makeText(context, toastMessage, Toast.LENGTH_SHORT).show()
                }
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorit",
                    tint = if (isFavorite) Color.Red else Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(64.dp))

        Button(
            onClick = { updateQuoteAndBackground() },
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF4081)),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            Text(text = "Generasi Kutipan Baru", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    RandomQuotesGeneratorTheme {
        QuoteGeneratorApp()
    }
}