package io.github.akrishna87.mymusic

import android.content.Context
import org.json.JSONObject

/**
 * The gods that God songs are sorted under. [strong] names say "god song" on their own;
 * [weak] ones are also everyday names or film words ("Kanna", "Krishna", "Lakshmi"), so they
 * only count when the song is also marked devotional (see [GodSongs.MARKERS]).
 */
enum class God(val label: String, val strong: List<String>, val weak: List<String> = emptyList()) {
    SHIVA(
        "Shiva",
        listOf("shiva", "siva", "sivan", "shivan", "shivam", "sivam", "sivaya", "shivaya", "namashivaya", "eswara", "easwara", "eshwara",
            "nataraja", "arunachala", "mahadev", "mahadeva", "sambo", "shambo", "parameswara", "thevaram", "thiruvasagam", "thiruvasakam"),
        listOf("shankara", "sankara", "ishwar", "nandi", "rudra"),
    ),
    MURUGAN(
        "Murugan",
        listOf("muruga", "murugan", "murugane", "karthikeya", "kartikeya", "skanda", "kandha", "kanda sashti", "kandha sashti", "subramanya",
            "subramaniya", "shanmuga", "arumuga", "thiruchendur", "tiruchendur", "swamimalai", "thiruparankundram", "thiruppugazh", "kavadi"),
        listOf("velan", "vel", "senthil", "palani", "kumara", "saravana"),
    ),
    VINAYAGAR(
        "Vinayagar",
        listOf("vinayagar", "vinayaga", "vinayaka", "ganesha", "ganesh chaturthi", "ganapathi", "ganapati", "pillaiyar", "pillayar",
            "vigneshwara", "vighneshwara", "gajanana", "ganapathy"),
        listOf("ganesh", "vigneswara"),
    ),
    AMMAN(
        "Amman",
        listOf("amman", "mariamman", "mariyamman", "karumariamman", "samayapuram", "kaliamman", "angalamman", "bhagavathi", "bagavathi",
            "mahishasura", "devi mahatmyam", "lalitha sahasranamam"),
        listOf("kali", "kaali", "durga", "shakthi", "sakthi", "shakti", "meenakshi", "kamakshi", "parvathi", "lakshmi", "saraswathi",
            "bhavani", "amma", "devi", "ambal", "abirami"),
    ),
    PERUMAL(
        "Perumal",
        listOf("perumal", "venkatesa", "venkateswara", "venkatesha", "tirupati", "thirupathi", "tirupathi", "narayana",
            "ranganatha", "srirangam", "panduranga", "vittala", "vithala", "thiruppavai", "hare krishna", "hare rama", "vishnu sahasranamam",
            "suprabhatam", "suprabhatham"),
        listOf("krishna", "kanna", "kannan", "rama", "raama", "ram", "raghava", "balaji", "srinivasa", "vishnu", "hari", "madhava", "gopala",
            "mukunda", "narasimha", "govinda", "andal", "alwar"),
    ),
    AYYAPPAN(
        "Ayyappan",
        listOf("ayyappa", "ayyappan", "ayyapa", "sabarimala", "sabari", "swamiye saranam", "saranam ayyappa", "manikanta", "hariharasutha",
            "harivarasanam", "irumudi"),
    ),
    HANUMAN("Hanuman", listOf("hanuman", "anjaneya", "anjaneyar", "maruthi", "hanuman chalisa", "bajrang")),
    SAI_BABA("Sai Baba", listOf("sai baba", "shirdi", "saibaba", "sai ram", "sairam")),
    JESUS("Jesus", listOf("jesus", "yesu", "yesuve", "christ", "christian", "hallelujah", "alleluia", "christmas carol", "karthar", "kartharai")),
    ALLAH("Allah", listOf("allah", "nabi", "nagoor", "nagore", "qawwali", "naat")),
    OTHER("Other god songs", emptyList()),
}

object GodSongs {
    /** Words that mark a song, album or folder as devotional. */
    val MARKERS = listOf(
        "devotional", "devotionals", "bhakti", "bakthi", "bhakthi", "god songs", "god song", "sami padal", "saami", "swami songs",
        "slokam", "slokas", "sloka", "shloka", "stotram", "stothram", "sthothram", "bhajan", "bhajans", "bajanai", "bhajanai", "mantra",
        "mantras", "manthram", "pooja", "puja", "namavali", "ashtakam", "aarti", "aarathi", "arathi", "kavasam", "kavacham", "chalisa",
        "sahasranamam", "suprabhatam", "suprabhatham", "abhishekam", "gayatri", "keerthanai", "kirtan", "spiritual", "hymn", "hymns",
        "worship", "prayer", "prayers",
    )

    const val NOT_GOD = "none"
    private const val KEY = "godChoices"

    /** Lowercase, letters only, with the spelling differences of romanised Tamil and Hindi evened out. */
    fun norm(text: String): String {
        var s = text.lowercase().replace(Regex("[^\\p{L}\\p{N}]+"), " ")
        s = s.replace("sh", "s").replace("th", "t").replace("dh", "d").replace("bh", "b").replace("kh", "k")
            .replace("zh", "l").replace("w", "v").replace("ee", "i").replace("oo", "u").replace("y", "i")
        s = s.replace(Regex("(\\p{L})\\1+"), "$1")
        return " " + s.replace(Regex("\\s+"), " ").trim() + " "
    }

    private class Words(val all: List<String>) {
        // A word matches at the start of a word in the text, so "muruga" also finds "Murugane" and "Murugaa".
        val forms = all.map { " " + norm(it).trim() }.distinct()
        fun foundIn(text: String) = forms.any { text.contains(it) }
        fun countIn(text: String) = forms.count { text.contains(it) }
    }

    private val markers = Words(MARKERS)
    private val strong = God.entries.associateWith { Words(it.strong) }
    private val weak = God.entries.associateWith { Words(it.weak) }

    /** Which god a song is for, judged from its title, album, folder and file name; null if it isn't a god song. */
    fun detect(song: Song): God? {
        val text = norm(listOf(song.title, song.album, song.folder.replace('/', ' '), song.fileName.substringBeforeLast('.')).joinToString(" "))
        val devotional = markers.foundIn(text)
        val scores = God.entries.associateWith { god ->
            3 * strong.getValue(god).countIn(text) + if (devotional) weak.getValue(god).countIn(text) else 0
        }
        val best = scores.filterValues { it > 0 }.maxByOrNull { it.value }?.key
        return best ?: if (devotional) God.OTHER else null
    }

    /** The god a song is under: your choice if you made one, else as detected. */
    fun godOf(song: Song, choices: Map<String, String>): God? = when (val c = choices[song.id]) {
        null -> detect(song)
        NOT_GOD -> null
        else -> God.entries.firstOrNull { it.name == c } ?: detect(song)
    }

    /** God songs by god, in the order of [God], leaving out gods with no songs. */
    fun group(songs: List<Song>, choices: Map<String, String>): Map<God, List<Song>> {
        val byGod = songs.mapNotNull { s -> godOf(s, choices)?.let { it to s } }.groupBy({ it.first }, { it.second })
        return God.entries.mapNotNull { g -> byGod[g]?.let { g to it } }.toMap()
    }

    fun loadChoices(context: Context): Map<String, String> = try {
        val o = JSONObject(context.getSharedPreferences("ui", 0).getString(KEY, "{}") ?: "{}")
        o.keys().asSequence().associateWith { o.getString(it) }
    } catch (e: Exception) {
        emptyMap()
    }

    fun saveChoices(context: Context, choices: Map<String, String>) {
        context.getSharedPreferences("ui", 0).edit().putString(KEY, JSONObject(choices).toString()).apply()
    }
}
