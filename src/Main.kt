fun swapMinMax(list: MutableList<Int>): List<Int> {
    if (list.isEmpty()) return list

    val minIndex = list.indexOf(list.minOrNull()!!)
    val maxIndex = list.indexOf(list.maxOrNull()!!)

    val temp = list[minIndex]
    list[minIndex] = list[maxIndex]
    list[maxIndex] = temp

    return list
}

fun toSet(list: List<Int>): Set<Int> {
    return list.toSet()
}

fun main() {
    // 1 - list
    val list = mutableListOf(10, 5, 3, 8, 15, 2)
    println("Исходный список: " + list)

    val swappedList = swapMinMax(list)
    println("После перестановки min и max: " + swappedList)

    println("---------------------------------------------")

    // 2 - set
    val numbers = listOf(1, 2, 2, 3, 4, 4, 5)
    val mySet = toSet(numbers)

    println("Полученное множество: " + mySet)
    println("Мощность множества: " + mySet.size)

    println("---------------------------------------------")

    // 3 - map
    val lines = listOf(
        "Хроменков ручка 5",
        "Карпов маркер 2",
        "Хроменков маркер 3",
        "Хроменков ручка 2",
        "Майоров блокнот 1",
        "Карпов ручка 10"
    )

    val database = sortedMapOf<String, MutableMap<String, Int>>()

    for (line in lines) {
        val parts = line.split(" ")
        val buyer = parts[0]
        val product = parts[1]
        val quantity = parts[2].toInt()

        if (database.containsKey(buyer) == false) {
            database[buyer] = sortedMapOf()
        }

        val buyerGoods = database[buyer]!!
        val currentQuantity = buyerGoods.getOrDefault(product, 0)
        buyerGoods[product] = currentQuantity + quantity
    }

    for ((buyer, goods) in database) {
        println(buyer + ":")
        for ((product, quantity) in goods) {
            println("  " + product + " " + quantity)
        }
    }
}