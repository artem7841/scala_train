import scala.beans.BeanProperty

// 1
class Counter {
  private var value = 0
  def increment() {
    if (value < Int.MaxValue) value += 1
  }
  def current() = value
}

// 2
class BankAccount {
  private var _balance = 0
  def balance() = { _balance }
  def deposit(n: Int) { _balance += n }
  def withdraw(n: Int) { _balance -= n}
}

// 3
class Time {
  private var _hours = 0
  private var _minutes = 0
  def hours() = { _hours }
  def minutes() = { _minutes }
}

object Time {
  def apply(h: Int, m: Int): Time = {
    val t = new Time
    t._minutes = m
    t._hours = h
    t
  }
}

val test = Time(12, 12)
test.hours()

// 5
class Student (
  @BeanProperty var name: String,
  @BeanProperty var id: Long
)

val std = new Student("artem", 22)
std.setId(22)

// 6
class Person(val name: String, private var initage: Int) {
  private var _age = if (initage >= 0) initage else 0

  def age_=(n: Int): Unit = {
    _age = n
  }

  def age(): Int = { _age }
}

val p = new Person("tim", 21)
p.age = 12
p.age
p.name

// 7
class Person2(name: String) {
  private val parts = name.split(" ", 2)
  val firstName: String =  parts(0)
  val secondName: String =  parts(1)
}
val p2 = new Person2("Artem Zubkov")
p2.firstName
p2.secondName

// 10

class Employee(val name: String, var salary: Double) {
  def this() { this("John Q. Public", 0.0) }
}

class Empl2 {
  var name: String = "John Q. Public"
  var salary: Double = 0.0

  def this(name: String, salary: Double) {
    this()
    this.name = name
    this.salary = salary
  }
}



