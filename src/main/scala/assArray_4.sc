// 1
val price = Map("phone" -> 59900, "Car" -> 200000, "Macbook" -> 81550)
val newPrice = for ((name, price) <- price) yield name -> price * 1.1