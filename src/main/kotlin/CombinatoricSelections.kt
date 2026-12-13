import base.*

class CombinatoricSelections: Solution {

	override val rightSolution = 4075L

	// Solution With pascal triangle

	private val pascalTriangle = Array(101) { LongArray(101) }

	override fun solve(): Long {
		pascalTriangle[0] = longArrayOf(1L)
		pascalTriangle[1] = longArrayOf(1L,1L)

		for(n in 0 until  101){
			for(r in 0 .. n){
                when (r) {
                    0 -> pascalTriangle[n] = LongArray(n + 1) { 1L }
                    n -> pascalTriangle[n][r] = 1L
                    else -> {
						 pascalTriangle[n][r] = pascalTriangle[n - 1][r] + pascalTriangle[n - 1][r - 1]
						val sum = pascalTriangle[n - 1][r] + pascalTriangle[n - 1][r - 1]
						if (sum > 1_000_000L) {
							pascalTriangle[n][r] = 1_000_001L
						} else {
							pascalTriangle[n][r] = sum
						}
					}
                }
			}
		}

		return pascalTriangle
			.flatMap{ it.asIterable() }
			.toLongArray()
			.count { it > 1000000L }.toLong()
	}
 }