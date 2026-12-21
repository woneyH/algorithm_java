import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val sb = StringBuilder()

    val N = br.readLine().toInt()
    var arr = Array(N) { IntArray(2) }
    for (i in 0..<N) {
        val st = StringTokenizer(br.readLine())
        arr[i][0] = st.nextToken().toInt()
        arr[i][1] = st.nextToken().toInt()
    }

    arr.sortWith(compareBy<IntArray> { it[0] }.thenBy { it[1] })

    for(i in arr.indices) {
        sb.append(arr[i][0]).append(" ").append(arr[i][1])
        sb.append("\n")
    }
    print(sb)
}
