import base.*
import kotlin.math.floor
import kotlin.math.sqrt

private const val LIMIT = 1000000
private const val FLOOR = 56004

class PrimeDigitReplacements: Solution {

	override val rightSolution = 121313L
	override fun solve(): Long {
		val isPrime = generateSieve()
		val targetDigits = charArrayOf('0', '1', '2')

		for (candidate in FLOOR..LIMIT) {
			if (!isPrime[candidate]) continue

			val text = candidate.toString()

			for (targetDigit in targetDigits) {
				val positions = (0 until text.lastIndex).filter { index ->
					text[index] == targetDigit
				}

				if (positions.size == 3) {
					val primeFamily = mutableListOf<Int>()

					for (replacement in '0'..'9') {
						if (replacement == '0' && 0 in positions) continue

						val chars = text.toCharArray()
						for (pos in positions) {
							chars[pos] = replacement
						}

						val generatedNumber = String(chars).toInt()
						if (isPrime[generatedNumber]) {
							primeFamily.add(generatedNumber)
						}
					}

					if (primeFamily.size == 8) {
						return primeFamily.first().toLong()
					}
				}
			}
		}
		return 0L
	}

	fun generateSieve(): BooleanArray{
		val isPrime = BooleanArray(LIMIT + 1) { true }

		isPrime.apply {
			this[0] = false
			this[1] = false
		}
		for(i in 2 .. floor(sqrt(LIMIT.toDouble())).toInt()){
			if(isPrime[i]){
				for (multiple in (i * i)..LIMIT step i) {
					isPrime[multiple] = false
				}
			}
		}
		return isPrime
	}
 }