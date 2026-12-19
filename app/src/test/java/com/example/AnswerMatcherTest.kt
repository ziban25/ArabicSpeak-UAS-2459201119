package com.example

import com.example.utils.AnswerMatcher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AnswerMatcherTest {

    @Test
    fun exactMatchWithHarakat_returns100Percent() {
        val score = AnswerMatcher.similarity("قِطَّةٌ", "قِطَّةٌ")
        assertEquals(1.0, score, 0.001)
        assertTrue(AnswerMatcher.isMatch("قِطَّةٌ", "قِطَّةٌ"))
    }

    @Test
    fun matchWithoutHarakat_stripsDiacriticsAndMatches() {
        assertTrue(AnswerMatcher.isMatch("قطة", "قِطَّةٌ"))
    }

    @Test
    fun taMarbutahNormalizedToHa_matches() {
        assertTrue(AnswerMatcher.isMatch("قطه", "قِطَّةٌ"))
    }

    @Test
    fun differentWord_doesNotMatch() {
        assertFalse(AnswerMatcher.isMatch("كلب", "قِطَّةٌ"))
    }

    @Test
    fun digitConvertedToArabicNumberWord_matches() {
        assertTrue(AnswerMatcher.isMatch("1", "وَاحِدٌ"))
        assertTrue(AnswerMatcher.isMatch("٣", "ثَلَاثَةٌ"))
    }

    @Test
    fun emptyInput_doesNotMatch() {
        assertFalse(AnswerMatcher.isMatch("", "قِطَّةٌ"))
        assertEquals(0.0, AnswerMatcher.similarity("", "قِطَّةٌ"), 0.001)
    }
}
