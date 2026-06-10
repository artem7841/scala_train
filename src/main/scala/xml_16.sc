val doc = <html><head><title>Fred's Memoirs</title></head><body></body></html>
doc \\ "@title"


class Food(val name: String)
class Apple(override val name: String) extends Food(name)
class GreenApple(override val name: String) extends Apple(name)

class Box[-T] {
  def item() { new Food("bread") }
}

def f(box: Box[Apple]) = { println(box.item) }

val food = new Food("potato")
val apple = new Apple("green")
val boxApple = new Box[Food]
f(boxApple)


implicit class RichString(val s: String) {
  def isEmail(): Boolean = { s.contains("@") }
}

"hello@gmail.com".isEmail()


def eth(n: Int): Either[String, Int] = n match {
  case 1 => Right(1)
  case 0 => Left("Error")
}

val answ = eth(0) match {
  case Left(str) => println("err: " + str)
  case Right(int) => int
}
val answ2 = eth(0).getOrElse(println("err"))