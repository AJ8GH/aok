package io.github.aj8gh.aok.y26.d3

private const val TREE = '#'
fun part1(input: List<String>): Int {
  var numSquares = 0

  for ((i, row) in input.withIndex()) {
    for ((j, cell) in row.withIndex()) {
      if (cell != TREE) continue
      for (k in (j + 1)..row.lastIndex) {
        if (row[k] != TREE) continue
        val dist = k - j
        val edge = i + dist
        if (edge > input.lastIndex) continue
        if (input[edge][j] == TREE && input[edge][k] == TREE) numSquares++
      }
    }
  }
  return numSquares
}

fun part2(input: List<String>) = 0
