import scala.::
import scala.collection.mutable.ArrayBuffer

// 1
val arr = (1 to 10).toArray.dropRight(1)

// 2
val newArr = arr.grouped(2).map(n => n.reverse).toArray.flatten

// 3
val newArr2 = (for {
  n <- arr.grouped(2)
} yield n.reverse).toArray.flatten

// 4
val arrForSort: Array[Int] = Array(12, 3, -3, -5, 6, 0, 8, 9)
val sortedArr = arrForSort.filter(n => n > 0) ++ arrForSort.filter(n => n <= 0)

val (pos, rem) = arrForSort.partition(_ > 0)
val sortedArrImprove = pos ++ rem

// 5
val doubles = Array(2.3, 4.66, 4.55)
val m = doubles.sum / doubles.length


// 6
val reverseSorted = arr.sorted.reverse

val buf = ArrayBuffer(2, 1, 9, -6, 6, -4)
buf.sortInPlaceWith(_ > _)


// 7
val arrRepeat = Array(2, 3, 4, 4, 4, 2, 2)
arrRepeat.distinct

// 8
val newBuf = ArrayBuffer(2, 3, 4, -5, 6, -6, -9, -3, 2)
val ind = newBuf.indices.filter(newBuf(_) < 0).drop(1).reverse
ind.foreach(n => newBuf.remove(n))
newBuf

// 9
val newBuf2 = ArrayBuffer(2, 3, 4, -5, 6, -6, -9, -3, 2)
val firstNegIdx = newBuf.indexWhere(_ < 0)
var curPointer = firstNegIdx + 1

for (cur <- (firstNegIdx + 1) until newBuf2.length) {
  if (newBuf2(cur) >= 0) {
    newBuf2(curPointer) = newBuf2(cur)
  }
  curPointer = curPointer + 1
}

newBuf2.trimEnd(newBuf2.length - firstNegIdx - 1)
newBuf2