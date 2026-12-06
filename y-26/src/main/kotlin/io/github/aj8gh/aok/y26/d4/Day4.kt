package io.github.aj8gh.aok.y26.d4

private const val UNKNOWN = '?'

fun part1(input: List<String>) = input.sumOf { minInstructions(it) }

fun part2(input: List<String>) = minInstructions(input.joinToString(""))


private fun minInstructions(barcode: String) =
  (1..barcode.length).first {
    validChunk(barcode, it)
  }

private fun validChunk(barcode: String, chunk: Int): Boolean {
  val chunks = barcode.chunked(chunk)
  for (i in chunks.indices) {
    for (j in (i + 1)..chunks.lastIndex) {
      if (!validChunks(chunks[i], chunks[j])) return false
    }
  }
  return true
}

private fun validChunks(chunk1: String, chunk2: String) =
  chunk1.zip(chunk2).all { (a, b) ->
    a == UNKNOWN || b == UNKNOWN || a == b
  }
