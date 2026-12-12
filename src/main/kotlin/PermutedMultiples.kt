import base.*

class PermutedMultiples: Solution { 
	override val rightSolution = 142857L /* ENTER HERE THE SOLUTION RESULT */
	override fun solve(): Long{
		var n = 5
		var found = false

		while (!found) {
			found = hasSameDigits(n, (n*2)) && hasSameDigits(n, n*3) && hasSameDigits(n, n*4) && hasSameDigits(n, n*5) && hasSameDigits(n, n*6)
			n++
		}

		return (n - 1).toLong()
	}

	fun hasSameDigits(n: Int, n1: Int): Boolean {
		val nStr = n.toString()
		val n1Str = n1.toString()

		if(n1Str.length != nStr.length) return false

		return (n1Str.toList().sorted() == nStr.toList().sorted())
	}
 }