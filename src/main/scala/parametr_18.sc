import scala.collection.mutable.ArrayBuffer
import scala.language.implicitConversions

// 1
case class Pair[T, S] (first: T, second: S) {
  def swap(): Pair[S, T] = { new Pair(second, first) }
}
val p = new Pair[Int, String](2, "Str")
p.swap()

// 2
class Pair2[T] (var first: T, var second: T) {
  def swap(): Unit = {
    val temp = second
    second = first;
    first = temp
  }
}

// 3
object PairUtils {
  def swap[T, S](pair: Pair[T, S]): Pair[S, T] = {
    new Pair[S, T](pair.second, pair.first)
  }
}

// 6
def middle[T](itr: Iterable[T]): T = {
  val midIdx = itr.size / 2
  itr.toList(midIdx)
}
middle("World")

// 9


// my task
abstract class Cargo
class Food(name: String) extends Cargo
case class PremiumFood(name: String) extends Food(name)

class Box[+T](val item: T)

val food = new Food("apple")
val premiumFood = new PremiumFood("mango")

val box1 = new Box[Food](food)
val box2 = new Box[PremiumFood](premiumFood)
val box3: Box[Food] = box2
val box4: Box[PremiumFood] = box2

class Packer[-T] {
  def pack(item: T): Unit = { println(item) }
}

val packer1 = new Packer[PremiumFood]
val packer2 = new Packer[Food]
val packer3: Packer[PremiumFood] = packer2



class Network {
  case class Member(name: String, age: Int)
  val members = new ArrayBuffer[Network#Member]

  def add(name: String) = {
    members += new Member(name, 22)
  }
}

val m1 = new Network
val m2 = new Network
m1.add("artem")
m2.add("bob")
m1.members += m2.members(0)

case class Cat(name: String)
case class Dog(name:String)
implicit def catToDog(cat: Cat): Dog = { Dog(cat.name) }

def feedDod(dog: Dog) = {
  println(dog.name)
}

feedDod(new Cat("barsik"))

class RichString(val str: String) {
  def isEmail(): Boolean = { str.contains("@gmail") }
}

implicit def stringToRichString(str: String) = { new RichString(str) }
"gfgfg@".isEmail()