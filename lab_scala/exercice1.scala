object Exercice1 {
  def main(args: Array[String]) {
    println("Somme des nombres: " + sum(1, 10))
    println("Somme des carrés: " + sumSquares(1, 10))
    println("Somme des cubes: " + sumCubes(1, 10))
    println("Somme des nombres *2: " + sumDouble(1, 10))
    
    println("\nAvec sum2:")
    println("Somme des nombres: " + sum2(id, 1, 10))
    println("Somme des carrés: " + sum2(square, 1, 10))
    println("Somme des cubes: " + sum2(cube, 1, 10))
    println("Somme des nombres *2: " + sum2(double, 1, 10))
  }
  
  def sum(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element
    }
    total
  }
  
  def sumSquares(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element
    }
    total
  }
  
  def sumCubes(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element * element
    }
    total
  }
  
  def sumDouble(lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += element * 2
    }
    total
  }
  
  def sum2(func: Int => Int, lb: Int, ub: Int) = {
    var total = 0
    for (element <- lb to ub) {
      total += func(element)
    }
    total
  }
  
  def id(i: Int) = i
  def square(i: Int) = i * i
  def cube(i: Int) = i * i * i
  def double(i: Int) = i * 2
}