import scala.collection.mutable.ListBuffer

// 1
class BankAccount(initialBalance: Double) {
  private var balance = initialBalance
  def currentBalance = balance
  def deposit(amount: Double) = { balance += amount; balance }
  def withdraw(amount: Double) = { balance -= amount; balance }
}

class CheckingAccount(ib: Double) extends BankAccount(ib) {
  override def deposit(amount: Double): Double = super.deposit(amount - 1)
  override def withdraw(amount: Double): Double = super.withdraw(amount + 1)
}

val b = new CheckingAccount(20)
b.deposit(10)
b.currentBalance

// 2
class SavingsAccount(ib: Double) extends BankAccount(ib) {
  private var count = 0
  override def deposit(amount: Double): Double = { count match {
    case c if c < 3 => count += 1; super.deposit(amount)
    case _ => count += 1; super.deposit(amount - 1)
  }}
  override def withdraw(amount: Double): Double = { count match {
    case c if c < 3 => count += 1; super.withdraw(amount)
    case _ => count += 1; super.withdraw(amount + 1)
  }}
}

//3
abstract class Item {
  def price(): Int
  def description(): String
}

class SimpleItem (
  override val price: Int,
  override val description: String
                 ) extends Item

class Bundle extends Item {
  private val items = new ListBuffer[Item]()

  def add(item: Item): Unit = { items += item }

  override def price: Int = { items.map(_.price()).sum }

  override def description(): String = {
    if (items.length == 0) {
      "Empty packet"
    } else {
      val c = items.map(e => e.description()).mkString(", ")
      "Packet with items: " + c
    }
  }
}

val arr = new Bundle
arr.add(new SimpleItem(123, "first"))
arr.add(new SimpleItem(300, "second"))
arr.description()
arr.price

// 5
class Point(val x: Int, val y: Int)
class LabelPoint(val label: String, override val x: Int, override val y: Int)
  extends Point(x, y)

// 6
abstract class Shape {
  def centerPoint(): Point
}

class Rectangle(val x: Int,
                val y: Int,
                val width: Int,
                val height: Int)
  extends Shape {
  override def centerPoint(): Point = {
    new Point((x+width)/2, (y+height/2))
  }
}

val r = new Rectangle(0, 0, 100, 50)
r.centerPoint().x
r.centerPoint().y

// 7
