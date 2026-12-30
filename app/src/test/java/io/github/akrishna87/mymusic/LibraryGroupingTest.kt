package io.github.akrishna87.mymusic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LibraryGroupingTest {
    private fun song(id: String, title: String, composer: String = "", album: String = "") =
        songStub(id, title, "Singer", album).copy(composer = composer, albumKey = AlbumNames.keyFor(album, id), durationMs = 200_000)

    @Test
    fun `a music director whose songs have no album still lists them`() {
        val group = LibraryGrouping.composers(listOf(song("1", "One", "Raja"))).single()
        assertEquals(listOf("1"), group.songs.map { it.id })
        assertTrue(group.albums.isEmpty())
    }

    @Test
    fun `songs without an album come after the albums`() {
        val songs = listOf(song("1", "One", "Raja"), song("2", "Two", "Raja", album = "Movie"))
        assertEquals(listOf("2", "1"), LibraryGrouping.composers(songs).single().songs.map { it.id })
    }

    @Test
    fun `a name written twice in the tag lists the song once`() {
        val group = LibraryGrouping.composers(listOf(song("1", "One", "Raja, raja", album = "Movie"))).single()
        assertEquals(listOf("1"), group.songs.map { it.id })
    }

    @Test
    fun `Tamil titles that differ only in vowel signs are not duplicates`() {
        assertTrue(LibraryGrouping.duplicates(listOf(song("1", "கண்ணா"), song("2", "கண்ணே"))).isEmpty())
        assertEquals(1, LibraryGrouping.duplicates(listOf(song("1", "கண்ணா"), song("2", "கண்ணா"))).size)
    }
}
