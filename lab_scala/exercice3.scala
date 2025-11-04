import scala.io.Source

object Exercice3 {
  def main(args: Array[String]) {
    val l = (1 to 100).toList
    val f = l.filter(ele => ele % 2 == 0)
    val m = f.map(rec => rec * rec)
    val r = m.reduce((total, element) => total + element)
    
    println("Somme des carrés des nombres pairs [1-100]: " + r)
    
    val orderItems = Source.fromFile("part-00000").getLines.toList
    
    val orderItemsFilter = orderItems.filter(orderItem => orderItem.split(",")(1).toInt == 2)
    val orderItemsMap = orderItemsFilter.map(orderItem => orderItem.split(",")(4).toFloat)
    val orderItemsReduce = orderItemsMap.reduce((total, element) => total + element)
    
    println("Somme des prix pour le produit 2: " + orderItemsReduce)
  }
}