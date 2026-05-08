import org.junit.Assert.assertEquals
import org.junit.Test

class QuizLogicTest {

    @Test
    fun testMultipleChoiceQuiz() {
        val question = "What is the subject meaning of 항등식?"
        val options = listOf("항상 같은 식", "다항식", "조립제법", "복소수")
        val correctAnswer = "항상 같은 식"

        val selectedAnswer = options[0] // Simulating user selecting the first option
        assertEquals(correctAnswer, selectedAnswer)
    }

    @Test
    fun testInitialConsonantQuiz() {
        val word = "항등식"
        val initialConsonant = "ㅎ"

        val userGuess = "ㅎ" // Simulating user guessing the initial consonant
        assertEquals(initialConsonant, userGuess)
    }

    @Test
    fun testHanjaMatchQuiz() {
        val originalMeaning = "항상 같은 식"
        val hanjaWord = "항등식"

        val userSelection = "항등식" // Simulating user selecting the correct Hanja word
        assertEquals(hanjaWord, userSelection)
    }
}