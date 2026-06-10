import scala.reflect.ClassTag

// 2
def swap(tup: Tuple2[Int, Int]) = tup match {
  case (n, b) => (b, n)
}

swap((2, 3))

// 3
def swapArr[T: ClassTag](arr: Array[T]): Array[T] = arr match {
  case Array(a, b, tail @ _*) => Array(b, a) ++ tail
  case _ => arr
}

swapArr(Array(2, 3, 4))

// 5
def leafSum(tree: List[Any]): Int = {
  def elemSum(el: Any): Int = el match {
    case n: Int => n
    case l: List[_] => leafSum(l)
    case _ => 0
  }
  tree.map(n => elemSum(n)).sum
}
leafSum(List(1, 2, 3, List(2, 3), List(List(24, 5), 7)))

// 6
sealed abstract class BinaryTree
case class Leaf(value: Int) extends BinaryTree
case class Node(left: BinaryTree, right: BinaryTree) extends BinaryTree

def leafSum2(tree: BinaryTree): Int = tree match {
  case Leaf(v) => v
  case Node(l, r) => leafSum2(l) + leafSum2(r)
}

// 7
sealed abstract class BinaryTree2
case class Leaf2(value: Int) extends BinaryTree2
case class Node2(left: BinaryTree2*) extends BinaryTree2

def leafSum2(tree: BinaryTree2): Int = tree match {
  case Leaf2(v) => v
  case Node2(children @ _*) => children.map(n => leafSum2(n)).sum
}

val test = Node2(Node2(Leaf2(3), Leaf2(8)), Leaf2(2), Node2(Leaf2(5)))
leafSum2(test)


