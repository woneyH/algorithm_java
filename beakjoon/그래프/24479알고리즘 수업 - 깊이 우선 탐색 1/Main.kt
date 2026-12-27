import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer

lateinit var graph: Array<MutableList<Int>>
lateinit var visited: Array<Boolean>
lateinit var result: Array<Int>
var count = 0

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    var st = StringTokenizer(br.readLine())

    val N = st.nextToken().toInt()
    val M = st.nextToken().toInt()
    val startNode = st.nextToken().toInt()

    graph = Array(N+1) { mutableListOf<Int>() }
    visited = Array(N+1) { false }
    result = Array(N+1) { 0 }

    //노드 연결
    for (i in 0..<M) {
        st = StringTokenizer(br.readLine())
        val u = st.nextToken().toInt()
        val v = st.nextToken().toInt()
        graph[u].add(v)
        graph[v].add(u)
    }
    graph.forEach { it.sort() }
    dfs(startNode)
    var sb = StringBuilder()
    for(i in 1..<result.size) {
        sb.append(result[i]).append("\n")
    }

    print(sb)
}


fun dfs(startNode: Int) {
    if (visited[startNode]) return
    visited[startNode] = true
    result[startNode]=++count

    for(i in graph[startNode]) {
        if(!visited[i]) {
            dfs(i)
        }
    }
}
