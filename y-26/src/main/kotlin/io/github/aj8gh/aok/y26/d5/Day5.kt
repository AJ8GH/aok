package io.github.aj8gh.aok.y26.d5

private const val OCT = "oct"
private const val BKSP = "bksp"
private const val MULT = "*"
private const val DIV = "/"
private const val REPLACE = "->"

private val BUTTONS = Regex("\\[(\\w+|\\d->\\d|\\*?/?\\d)]")

fun part1(input: String) = solve(input, 3)

fun part2(input: String) = solve(input, Int.MAX_VALUE)

private fun solve(input: String, repetitions: Int): Int {
  val buttons = BUTTONS.findAll(input)
    .map { it.groups[1]!!.value }
    .toList()

  var possible = setOf(0)
  repeat(repetitions) {
    val possibleExpanded = possible
      .flatMap { buttons.map { b -> press(b, it) } }
      .toSet()
    if (possibleExpanded.size == possible.size) return possible.sum()
    possible = possibleExpanded.toSet()
  }
  return possible.sum()
}

fun press(b: String, v: Int): Int {
  val result = when {
    b == OCT -> v.toString(8).toInt()
    b == BKSP -> v / 10
    b.startsWith(MULT) -> v * b.last().digitToInt()
    b.startsWith(DIV) -> v / b.last().digitToInt()
    b.contains(REPLACE) -> v.toString().replace(b.first(), b.last()).toInt()
    else -> v * 10 + b.toInt()
  }

  return if (result > 9999) v
  else result
}
