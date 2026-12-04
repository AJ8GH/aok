package io.github.aj8gh.aok.y26.d3

import getInput
import getInputNumbered
import io.github.aj8gh.aok.util.DAY_3
import io.github.aj8gh.aok.util.EX0
import io.github.aj8gh.aok.util.EX10
import io.github.aj8gh.aok.util.EX11
import io.github.aj8gh.aok.util.EX12
import io.github.aj8gh.aok.util.EX13
import io.github.aj8gh.aok.util.EX14
import io.github.aj8gh.aok.util.EX15
import io.github.aj8gh.aok.util.EX3
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_1
import io.github.aj8gh.aok.util.INPUT_PROVIDER_PART_2
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

class Day3Test {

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
    private fun inputProviderPart1() = getInput(DAY_3, 1, 1, 1, 1, 2, 2, 2, 2, 5, 30, 352)

    @JvmStatic
    private fun inputProviderPart2() = getInputNumbered(
      DAY_3,
      Pair(EX0, 1),
      Pair(EX10, 1),
      Pair(EX11, 1),
      Pair(EX12, 1),
      Pair(EX13, 6),
      Pair(EX14, 6),
      Pair(EX3, 5),
      Pair(EX15, 196),
      answer = 1794,
    )
  }
}
