package io.github.aj8gh.aok.y26.d3

private const val TREE = '#'
fun part1(input: List<String>): Int {
  var numSquares = 0
  for ((i, row) in input.withIndex()) {
    for ((j, cell) in row.withIndex()) {
      if (cell != TREE) continue
      var k = j + 1
      while (k <= input.lastIndex && k - j <= input.lastIndex - i) {
        if (
          row[k] == TREE
          && input[i + (k - j)][j] == TREE
          && input[i + (k - j)][k] == TREE
        ) {
          numSquares++
        }
        k++
      }
    }
  }
  return numSquares
}

fun part2(input: List<String>): Int {
  var numSquares = 0
  val trees = mutableListOf<Pair<Int, Int>>()
  for ((i, row) in input.withIndex()) {
    for ((j, cell) in row.withIndex()) {
      if (cell == TREE) trees.add(Pair(i, j))
    }
  }
  for ((i, t) in trees.withIndex()) {
    for (j in (i + 1)..trees.lastIndex) {
      val u = trees[j]
      if (u.second <= t.second) continue
      val horizontal = u.second - t.second
      val vertical = u.first - t.first
      val tL = Pair(t.first + horizontal, t.second - vertical)
      val uL = Pair(u.first + horizontal, u.second - vertical)
      if (
        tL.first in input.indices && tL.second in input[tL.first].indices
        && uL.first in input.indices && uL.second in input[uL.first].indices
        && input[tL.first][tL.second] == TREE
        && input[uL.first][uL.second] == TREE
      ) numSquares++
    }
  }
  return numSquares
}
