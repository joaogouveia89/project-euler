import base.*
import java.math.BigInteger

class LychrelNumbers: Solution { 
	override val rightSolution = 0L /* ENTER HERE THE SOLUTION RESULT */

	private fun String.isPalindrome(): Boolean =
			reversed() == this

	private fun isLychrelNumber(n: Long): Boolean{
		var currentN = BigInteger.valueOf(n)
		var found = false
		var attempt = 0

		while (attempt < 50 && !found){
			currentN = currentN
				.toString()
				.let {
					it.reversed().toBigInteger() + currentN
			    }

			found = currentN.toString().isPalindrome()
			attempt++
		}
		return !found
	}

	override fun solve(): Long{
		var counter = 0
		for (n in 10 until 10000L){
			if(isLychrelNumber(n)){
				counter++
			}
		}
		return counter.toLong()
	}
 }