import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class KotlitalianoTest {
    @Test
    fun `mentre evaluates its condition at every turn`() {
        var i = 0
        mentre({ i < 3 }) { i++ }
        assertEquals(3, i)
    }

    @Test
    fun `mentre never runs when the condition is false`() {
        var turns = 0
        mentre({ false }) { turns++ }
        assertEquals(0, turns)
    }

    @Test
    fun `mappaDi takes Coppia and Pair`() {
        val expected = mapOf("uno" to 1, "due" to 2)
        assertEquals(expected, mappaDi(Coppia("uno", 1), Coppia("due", 2)))
        assertEquals(expected, mappaDi("uno" to 1, "due" to 2))
        assertEquals(emptyMap(), mappaDi<String, Int>(*emptyArray<Coppia<String, Int>>()))
    }

    @Test
    fun `mappaMutabileDi takes Coppia and can be changed`() {
        val map = mappaMutabileDi(Coppia("uno", 1))
        map["due"] = 2
        assertEquals(mapOf("uno" to 1, "due" to 2), map)
    }

    @Test
    fun `e and o with a block do not run it when the result is known`() {
        var ran = false
        assertFalse(false e { ran = true; true })
        assertTrue(true o { ran = true; false })
        assertFalse(ran)
        assertTrue(true e { true })
        assertFalse(false o { false })
    }

    @Test
    fun `e and o with values`() {
        assertTrue(true e true)
        assertFalse(true e false)
        assertTrue(false o true)
    }
}
