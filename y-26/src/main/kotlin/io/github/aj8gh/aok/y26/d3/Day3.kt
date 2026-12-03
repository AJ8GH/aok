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

fun part2(input: List<String>) = 0
