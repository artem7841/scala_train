import scala.collection.mutable.ArrayBuffer

// 3
class Fraction(n: Int, d: Int) {
  private val num: Int = if (d == 0) 1 else n * sign(d) / gcd(n, d);
  private val den: Int = if (d == 0) 0 else d * sign(d) / gcd(n, d);

  override def toString = num + "/" + den

  def sign(a: Int) = if (a > 0) 1 else if (a < 0) -1 else 0

  def gcd(a: Int, b: Int): Int = if (b == 0) Math.abs(a) else gcd(b, a % b)

  def +(other: Fraction): Fraction = {
    val dd = other.den * this.den
    val nn = num * other.den + other.num * den
    new Fraction(nn, dd)
  }

  def -(other: Fraction): Fraction = {
    new Fraction(this.num * other.den - other.num * this.den, this.den * other.den)
  }

  // 3. Умножение (*)
  def *(other: Fraction): Fraction = {
    new Fraction(this.num * other.num, this.den * other.den)
  }

  // 4. Деление (/)
  def /(other: Fraction): Fraction = {
    new Fraction(this.num * other.den, this.den * other.num)
  }
}
val fisrt = new Fraction(1, 5)
val sec = new Fraction(1, 5)
fisrt + sec

// 4
class Money(val dol: Int, val cent: Int) {
  def +(other: Money): Money = {
    val ost: Int = (this.cent + other.cent) / 100
    new Money(this.dol + other.dol + ost, (this.cent + other.cent) % 100)
  }
  def ==(other: Money): Boolean = {
    this.dol == other.dol && this.cent == other.cent
  }
}
val f = new Money(2, 4)
val s = new Money(2, 4)
(f == s)

// 7
class BitSequnce(var data: Long) {
  def apply(index: Int): Boolean = {
    (data & (1L << index)) != 0L
  }

  def update(index: Int, value: Boolean): Unit = {
    require(index >= 0 && index < 64, "Индекс должен быть от 0 до 63")

    if (value) {
      data = data | (1L << index)
    } else {
      data = data & ~(1L << index)
    }
  }
}
