package io.github.aj8gh.aok.y26.d2

private val POSITIONS = "roygbv".withIndex().associate { (i, v) -> v to i }

fun part1(input: String): Int {
  var curr = 'r'
  var distance = 0
  for (next in input) {
    distance += getDistanceToNext(curr, next)
    curr = next
  }
  return distance
}

fun part2(input: String) = 0

private fun getDistanceToNext(current: Char, next: Char): Int {
  val currPos = POSITIONS[current]!!
  val nextPos = POSITIONS[next]!!
  val dist = nextPos - currPos
  return if (dist <= 0) dist + POSITIONS.size else dist
}
