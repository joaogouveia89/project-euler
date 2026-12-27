import base.*
import java.io.File

class PokerHands: Solution { 
	override val rightSolution = 376L /* ENTER HERE THE SOLUTION RESULT */

	private fun getCardValue(card: String): Int {
		val cardValues = listOf("2", "3", "4", "5", "6", "7", "8", "9", "T", "J", "Q","K", "A")
		return cardValues.indexOf(card.dropLast(1))
	}

	private fun evaluateHand(hand: List<String>): EvaluatedHand {
		val cardOccurrences = hand.groupingBy { getCardValue(it) }.eachCount()
		val occurrences = cardOccurrences.values.sortedDescending()

		val valuesDesc = hand.map { getCardValue(it) }.sortedDescending()
		val valuesAsc = valuesDesc.reversed()
		val suits = hand.map { it.last() }

		val isFlush = suits.distinct().size == 1
		val isNormalStraight = valuesAsc.zipWithNext().all { (a, b) -> b - a == 1 }
		val isWheelStraight = valuesAsc == listOf(0, 1, 2, 3, 12)
		val isStraight = isNormalStraight || isWheelStraight

		val straightHighCard = when {
			isWheelStraight -> 3
			isStraight -> valuesDesc.first()
			else -> -1
		}

		val rank = when {
			isFlush && isStraight -> HandRank.STRAIGHT_FLUSH
			occurrences == listOf(4, 1) -> HandRank.FOUR_OF_A_KIND
			occurrences == listOf(3, 2) -> HandRank.FULL_HOUSE
			isFlush -> HandRank.FLUSH
			isStraight -> HandRank.STRAIGHT
			occurrences == listOf(3, 1, 1) -> HandRank.THREE_OF_A_KIND
			occurrences == listOf(2, 2, 1) -> HandRank.TWO_PAIRS
			occurrences == listOf(2, 1, 1, 1) -> HandRank.ONE_PAIR
			else -> HandRank.HIGH_CARD
		}

		fun keysWithCount(count: Int) =
			cardOccurrences.filterValues { it == count }.keys.sortedDescending()

		val tieBreakers = when (rank) {
			HandRank.STRAIGHT_FLUSH, HandRank.STRAIGHT -> listOf(straightHighCard)
			HandRank.FOUR_OF_A_KIND -> keysWithCount(4) + keysWithCount(1)
			HandRank.FULL_HOUSE -> keysWithCount(3) + keysWithCount(2)
			HandRank.THREE_OF_A_KIND -> keysWithCount(3) + keysWithCount(1)
			HandRank.TWO_PAIRS -> keysWithCount(2) + keysWithCount(1)
			HandRank.ONE_PAIR -> keysWithCount(2) + keysWithCount(1)
			HandRank.FLUSH, HandRank.HIGH_CARD -> valuesDesc
		}

		return EvaluatedHand(rank, tieBreakers)
	}

	private fun compareHands(
		hand1: EvaluatedHand,
		hand2: EvaluatedHand
	): Int {

		val rankComparison = hand1.rank.compareTo(hand2.rank)

		if (rankComparison != 0) {
			return rankComparison
		}

		return hand1.tieBreakers.zip(hand2.tieBreakers)
			.firstOrNull { (a, b) -> a != b }
			?.let { (a, b) -> a.compareTo(b) }
			?: 0
	}

	override fun solve(): Long{
		val inputFile = getLongInput("poker.txt")
		val inputArray = File(inputFile).readLines()
		var playerOneWinsCounter = 0

		inputArray
			.filter { it.isNotBlank() }
			.forEach { line ->
				val cardsList = line.trim().split(Regex("\\s+"))
				val player1Hand = cardsList.take(5)
				val player2Hand = cardsList.takeLast(5)

				val eval1 = evaluateHand(player1Hand)
				val eval2 = evaluateHand(player2Hand)

				if (compareHands(eval1, eval2) > 0) {
					playerOneWinsCounter++
				}
			}
		return playerOneWinsCounter.toLong()
	}
 }

private data class EvaluatedHand(
	val rank: HandRank,
	val tieBreakers: List<Int>
)

private enum class HandRank{
	HIGH_CARD,
	ONE_PAIR,
	TWO_PAIRS,
	THREE_OF_A_KIND,
	STRAIGHT,
	FLUSH,
	FULL_HOUSE,
	FOUR_OF_A_KIND,
	STRAIGHT_FLUSH,
}