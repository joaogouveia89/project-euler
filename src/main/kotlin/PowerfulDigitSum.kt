import base.*
import java.math.BigInteger

class PowerfulDigitSum: Solution {
	override val rightSolution = 972L

	override fun solve(): Long {
		var greatest = 0L
		for (a in 1 until 100) {
			if (a % 10 == 0) continue
			for (b in 1 until 100) {
				val result = BigInteger.valueOf(a.toLong()).pow(b)
				val digitsSum = result.toString().sumOf { it.digitToInt().toLong() }
				if (digitsSum > greatest)
					greatest = digitsSum
			}
		}
		return greatest
	}
}