package io.github.aj8gh.aok.y26.d4

private const val UNKNOWN = '?'

fun part1(input: List<String>) = input.sumOf { minInstructions(it) }

fun part2(input: List<String>) = 0

private fun minInstructions(barcode: String): Int {
  for (chunk in 1..barcode.length) {
    if (validChunk(barcode, chunk)) return chunk
  }
  return barcode.length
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

private fun validChunks(a: String, b: String): Boolean {
  for (i in a.indices) {
    when {
      i > b.lastIndex -> return true
      a[i] == UNKNOWN || b[i] == UNKNOWN -> continue
      a[i] != b[i] -> return false
    }
  }
  return true
}
