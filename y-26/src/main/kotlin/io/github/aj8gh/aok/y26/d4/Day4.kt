package io.github.aj8gh.aok.y26.d4

private const val UNKNOWN = '?'
private val LETTERS = Regex("[a-z]")

fun part1(input: List<String>): Int {
  return input.sumOf { minInstructions(it) }
}

fun part2(input: List<String>) = 0

private fun minInstructions(barcode: String): Int {
  /*
  1. check if 1 instruction works
  2. if not, from 2 to barcode.size chunks
    a. for i in barcode
    b. use i as starting position
    c. then check if every chunk works until end
    d. look back and check every chunk until 0
   */
  val distinctLetters = LETTERS.findAll(barcode)
    .map { it.value }
    .distinct()
    .count()

  if (distinctLetters <= 1) return 1

  var chunk = distinctLetters

  // check chunk sizes starting from number of non-unknown distinct chars
  while (chunk < barcode.length) {

    var i = 0

    // check every starting position for that chunk size
    while (i < chunk) {

      var valid = true
      val template = barcode.substring(i, minOf(barcode.lastIndex, i + chunk))
      var j = i
      // check every chunk in both directions from that starting position
      // check forwards:
      while (j < barcode.lastIndex) {

        j += chunk
        if (!validChunk(barcode, j, chunk, template)) {
          // give up on the forward checks, and that starting position since an invalid chunk was found
          valid = false
          break
        }
      }
      if (!valid) {
        // give up on that starting position as found to be invalid
        i++
        continue
      }

      // check backwards:
      j = i
      while (j > 0) {

        j -= chunk
        if (!validChunk(barcode, j, chunk, template)) {
          // give up on the backward checks, and that starting position since an invalid chunk was found
          valid = false
          break
        }
      }
      if (valid) return chunk
      i++
    }
    chunk++
  }

  return chunk
}

private fun validChunk(
  barcode: String,
  j: Int,
  chunk: Int,
  template: String,
): Boolean {
  for (i in j..<(j + chunk)) {
    if (i < 0)
      continue
    if (i > barcode.lastIndex) {
      return true
    }
    if (template[i - j] == UNKNOWN || barcode[i] == UNKNOWN) {
      continue
    }
    if (template[i - j] != barcode[i]){
      return false
    }
  }
  return true
}
