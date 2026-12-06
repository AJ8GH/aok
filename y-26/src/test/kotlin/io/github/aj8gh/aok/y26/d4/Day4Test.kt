package io.github.aj8gh.aok.y26.d4

import getInput
import getInputNumbered
import io.github.aj8gh.aok.util.DAY_4
import io.github.aj8gh.aok.util.EX1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_2
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

class Day4Test {

  @ParameterizedTest
  @MethodSource(INPUT_PROVIDER_PART_1)
  fun part1(input: List<String>, expected: Int) =
    assertEquals(expected, part1(input))

  @ParameterizedTest
  @MethodSource(INPUT_PROVIDER_PART_2)
  fun part2(input: List<String>, expected: Int) =
    assertEquals(expected, part2(input))

  companion object {

    @JvmStatic
    private fun inputProviderPart1() = getInput(DAY_4, 16, 7990)

    @JvmStatic
    private fun inputProviderPart2() = getInputNumbered(
      DAY_4,
      Pair(EX1, 16),
      answer = 0,
    )
  }
}
