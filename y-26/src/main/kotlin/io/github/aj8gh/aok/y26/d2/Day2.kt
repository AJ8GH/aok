package io.github.aj8gh.aok.y26.d2

private const val CHARS = "roygbv"
private const val START = 'r'

private val POSITIONS = CHARS.withIndex().associate { (i, v) -> v to i }

fun part1(input: String): Int {
  var curr = START
  var distance = 0
  for (next in input) {
    distance += distanceToNext(curr, next)
    curr = next
  }
  return distance
}

fun part2(input: String): Int {
  val charCount = IntArray(POSITIONS.size)
  for (c in input) charCount[POSITIONS[c]!!]++
  var distance = charCount.first() * POSITIONS.size
  var curr = START
  for (i in charCount.lastIndex downTo 1) {
    if (charCount[i] == 0) continue
    val next = CHARS[i]
    distance += distanceToNext(curr, next)
    distance += (charCount[i] - 1) * POSITIONS.size
    curr = next
  }
  return distance
}

private fun distanceToNext(current: Char, next: Char): Int {
  val currPos = POSITIONS[current]!!
  val nextPos = POSITIONS[next]!!
  val dist = nextPos - currPos
  return if (dist <= 0) dist + POSITIONS.size else dist
}
