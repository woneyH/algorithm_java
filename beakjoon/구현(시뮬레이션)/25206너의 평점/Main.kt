import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    var list = mutableListOf<List<String>>()
    for(i in 0..<20) {
        list.add(br.readLine().split(" "))
    }
    var result = 0.0
    var sum = 0.0
    for(i in 0..list.lastIndex) {
        val score = list[i][1].toDouble()
        when(list[i][2]) {
            "A+" -> result+= (4.5*score)
            "A0" -> result+= (4.0*score)
            "B+" -> result+= (3.5*score)
            "B0" -> result+= (3.0*score)
            "C+" -> result+= (2.5*score)
            "C0" -> result+= (2.0*score)
            "D+" -> result+= (1.5*score)
            "D0" -> result+= (1.0*score)
        }
        if(list[i][2]=="P") continue
        sum += score
    }
    print("%.6f".format(result/sum))

}
