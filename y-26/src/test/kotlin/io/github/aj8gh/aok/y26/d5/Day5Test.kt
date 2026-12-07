package io.github.aj8gh.aok.y26.d5

import getInput
import io.github.aj8gh.aok.util.DAY_5
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_2
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

class Day5Test {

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
    private fun inputProviderPart1() = getInput(DAY_5, 4268, 17816)

    @JvmStatic
    private fun inputProviderPart2() = getInput(DAY_5, 35332647, 39998223)
  }
}
