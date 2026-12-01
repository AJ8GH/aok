package io.github.aj8gh.aok.y26.d1

fun part1(input: List<String>) = solve(input, compareBy { it.value })

fun part2(input: List<String>) = solve(input, compareByDescending { it.value })

private fun solve(
  input: List<String>,
  comparator: Comparator<Map.Entry<String, Int>>
) = input.groupingBy { it }
  .eachCount()
  .entries.sortedWith(comparator)
  .takeLast(3)
  .map { it.key.toInt() }
  .reduce { a, b -> a * b }
