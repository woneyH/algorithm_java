import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer


lateinit var list: Array<String>
lateinit var visited2: Array<Array<Boolean>>
var row = 0
var col = 0
fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    var st = StringTokenizer(br.readLine())
    row = st.nextToken().toInt()
    col = st.nextToken().toInt()

    list = Array(row) {br.readLine()}

    visited2 = Array(row) { Array(col) { false } }

    var count = 0
    for (i in 0..<row) {
        for (j in list[i].indices) {
            if (!visited2[i][j]) {
                val c = list[i][j]
                dfs(c, i, j)
                count++
            }
        }
    }
    println(count)
}

fun dfs(c: Char, startRow: Int, startCol: Int) {
    if (visited2[startRow][startCol]) return
    visited2[startRow][startCol] = true
    if (c == '-' && startCol + 1 < col) {
        val nextChar = list[startRow][startCol + 1]
        if (nextChar == '|') return
        dfs(nextChar, startRow, startCol + 1)
    } else if (c == '|' && startRow + 1 < row) {
        val nextChar = list[startRow+1][startCol]
        if (nextChar == '-') return
        dfs(nextChar, startRow + 1, startCol)

    }
}
