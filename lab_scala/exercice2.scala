class Order(val orderId: Int, val orderDate: String, val orderCustomerId: Int, var orderStatus: String) {
  println("Je suis dans le constructeur")
  
  override def toString = "Order("+ orderId+ ","+ orderDate + ","+ orderCustomerId + ","+ orderStatus +")"
}

object Exercice2 {
  def main(args: Array[String]) {
    var order = new Order(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    
    println(order.orderId)
    println(order.orderDate)
    println(order.orderCustomerId)
    println(order.orderStatus)
    
    order.orderStatus = "PENDING"
    println("Nouveau statut: " + order.orderStatus)
    
    println(order.toString)
  }
}