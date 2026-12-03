package io.github.aj8gh.aok.y26.d2

import getInput
import getInputNumbered
import io.github.aj8gh.aok.util.DAY_2
import io.github.aj8gh.aok.util.EX4
import io.github.aj8gh.aok.util.EX5
import io.github.aj8gh.aok.util.EX6
import io.github.aj8gh.aok.util.EX7
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_2
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

class Day2Test {

  @ParameterizedTest
  @MethodSource(INPUT_PROVIDER_PART_1)
  fun part1(input: List<String>, expected: Int) =
    assertEquals(expected, part1(input.first()))

  @ParameterizedTest
  @MethodSource(INPUT_PROVIDER_PART_2)
  fun part2(input: List<String>, expected: Int) =
    assertEquals(expected, part2(input.first()))

  companion object {

    @JvmStatic
    private fun inputProviderPart1() = getInput(DAY_2, 16, 11, 30, 35, 3315)

    @JvmStatic
    private fun inputProviderPart2() = getInputNumbered(
      DAY_2,
      Pair(EX4, 32),
      Pair(EX5, 33),
      Pair(EX6, 55),
      Pair(EX7, 103),
      answer = 5407,
    )
  }
}
