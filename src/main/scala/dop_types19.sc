def Closer(target: { def close(): Unit} ) { // структурный тип
  target.close()
}

class File {
  def close(): Unit = { println("fdf") }
}

val a = new File()
Closer(a)

trait Flyable { def fly(): Unit }
trait Swimmable { def swim(): Unit }

def Animal(obj: Flyable with Swimmable): Unit = { // составной тип
  obj.fly()
  obj.swim()
}

class Anim extends Flyable with Swimmable {
  def fly(): Unit = {
    println("fly")
  }
  def swim(): Unit = {
    println("swim")
  }
}

Animal(new Anim)



trait CreateBy[Author, Product]

val doc1: Anim CreateBy Product = ???
