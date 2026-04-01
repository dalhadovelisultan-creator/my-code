fun readDishName(): String {
    println("Введите название блюда:")
    val dishName = readln()
    return dishName
}

fun readDishPrice(): Int {
    println("Введите цену блюда (целое число):")
    val dishPrice = readln().toInt()
    return dishPrice
}

fun main() {
    val name = readDishName()
    val price = readDishPrice()

    println("Блюдо: $name")
    println("Цена: $price")
}