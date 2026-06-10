import java.io.PrintWriter
import scala.collection.SortedMap
import scala.io.Source
import scala.util.Using

object Files {
  val filename = "data.txt"
  val lines: List[String] = Using(Source.fromFile(filename)) {
    (source) => source.getLines().toList
  }.getOrElse(List.empty)
  def read(): Unit = {
    val filename = "data.txt"
    val source = Source.fromFile(filename)

    for (line <- source.getLines()) {
      println(line)
    }

    source.close()
  }

  def reverseFile(): Unit = {
    val reverseLines = lines.reverse
    Using(new PrintWriter(filename)) {
      writer => reverseLines.foreach(writer.println)
    }
  }

  // 2
  def replaceTab(): Unit = {
    val reverseLines = lines.map(l => replaceTabsWithSpaces(l, 8))
    Using(new PrintWriter(filename)) {
      writer => reverseLines.foreach(writer.println)
    }
  }

  def replaceTabsWithSpaces(line: String, tabSize: Int): String = {
    val sb = new StringBuilder()

    for (char <- line) {
      if (char == '\t') {
        // Считаем, сколько символов уже в строке
        val currentLength = sb.length
        // Вычисляем, сколько пробелов нужно до следующей границы столбца
        val spacesNeeded = tabSize - (currentLength % tabSize)
        sb.append(" " * spacesNeeded)
      } else {
        sb.append(char)
      }
    }
    sb.toString()
  }

  // 3
  def More12(): Unit = {
    lines.map(l => l.split(" ").map(s => if (s.length > 12) println(s)))
  }

  // 5
  def stepen2(): Unit = {
    Using(new PrintWriter("stp2.txt")) {
      (writer) => {
        val st: SortedMap[Int, Double] = SortedMap.from(
          (1 to 20).map(el => {
            val a = Math.pow(2, el)
            a.toInt -> 1 / a
          }))
        st.map(l => writer.println(l._1 + "\t" + l._2))
      }
    }
  }

}
