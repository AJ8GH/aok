package io.github.aj8gh.aok.y25.d9

import io.github.aj8gh.aok.util.DAY_9
import io.github.aj8gh.aok.util.EX1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_2
import io.github.aj8gh.aok.util.InputReader.Reader.readExample
import io.github.aj8gh.aok.util.InputReader.Reader.readInput
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

class Day9Test {

  @ParameterizedTest
  @MethodSource(INPUT_PROVIDER_PART_1)
  fun part1(input: List<String>, expected: Long) =
    assertEquals(expected, part1(input))

  @ParameterizedTest
  @MethodSource(INPUT_PROVIDER_PART_2)
  fun part2(input: List<String>, expected: Long) =
    assertEquals(expected, part2(input))

  companion object {

    @JvmStatic
    private fun inputProviderPart1() = getInput(50L, 50L, 4744899849L)

    @JvmStatic
    private fun inputProviderPart2() = getInput(24L, 27L, 0L)

    private fun getInput(example: Long, example1: Long, answer: Long) = listOf(
      Arguments.of(readExample(DAY_9), example),
      Arguments.of(readExample(DAY_9, EX1), example1),
      Arguments.of(readInput(DAY_9), answer),
    )
  }
}
